import { Client } from "@stomp/stompjs";
import SockJS from "sockjs-client";

export const createStompClient = (
  onMessage: (msg: any) => void,
  subscribePath: string,
) => {
  const backendApi = import.meta.env.VITE_BACKEND_URL ?? "";

  const client = new Client({
    webSocketFactory: () => new SockJS("http://localhost:3030/ws"),
    reconnectDelay: 5000,
    debug: (str) => console.log("Log: ", str),
  });

  console.log("Client Created!");

  client.onConnect = () => {
    client.subscribe(subscribePath, (message) => {
      const parsed: any = JSON.parse(message.body);
      onMessage(parsed);
    });
  };
  return client;
};
