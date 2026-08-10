import { Client, type StompSubscription } from "@stomp/stompjs";
import SockJS from "sockjs-client";

let client: Client | null = null;

const pendingSubscription = new Map<
    string,
    { onMessage: (msg: any) => void; subscription: StompSubscription | null }>();

const getClient = (): Client => {
    if (client) return client;

    client = new Client({
        webSocketFactory: () => new SockJS("http://localhost:3030/ws"),
        reconnectDelay: 5000,
        debug: (str) => console.log(str)
    })

    client.onConnect = () => {

        pendingSubscription.forEach((sub, path) => {
            sub.subscription = client!.subscribe(path, (message) => {
                const parsed: any = JSON.parse(message.body)
                sub.onMessage(parsed);
            })
        })

    }

    client.activate();

    return client;
}


export const subscribe = (onMessage: (msg: any) => void, subscribePath: string) => {
    const stompClient = getClient();

    pendingSubscription.set(subscribePath, { onMessage, subscription: null })

    if (stompClient.connected) {
        const sub = stompClient.subscribe(subscribePath, (message) => {
            const parsed: any = JSON.parse(message.body)
            onMessage(parsed)
        })
        pendingSubscription.get(subscribePath)!.subscription = sub;
    }

    return () => {
        pendingSubscription.get(subscribePath)?.subscription?.unsubscribe();
        pendingSubscription.delete(subscribePath)
    }
}

export const sendMessage = (destination: string, message: any) => {
    const stompClient = getClient();

    if (stompClient.connected) {
        stompClient.publish({
            destination,
            body: message
        })
    }
}

export const disconnectStomp = () => {
    client?.deactivate();
    client = null;
    pendingSubscription.clear();
}