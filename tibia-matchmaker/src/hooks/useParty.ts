import { Client } from "@stomp/stompjs";
import { useEffect, useRef, useState } from "react";
import type { PartyType } from "../types/PartyType";
import { createStompClient } from "../stompClient/StompClient";

export const useParty = (party: string | undefined) => {
  const clientRef = useRef<Client | null>(null);
  //   const { party, setParty } = useMatchmaking();
  const [accepted, setAccepted] = useState<String[]>([]);
  if (party !== undefined) {
    useEffect(() => {
      const client = createStompClient((p) => {
        if (p === "Accepted") {
          setAccepted((prev) => [...prev, p]);
        }
      }, `/topic/party/` + party);
      client.activate();
      clientRef.current = client;

      return () => {
        client.deactivate();
      };
    });
  }
  const acceptParty = (msg: PartyType) => {
    clientRef.current?.publish({
      destination: `app/matchmaker/accept`,
      body: JSON.stringify(msg),
    });
  };
  return { acceptParty, accepted };
};
