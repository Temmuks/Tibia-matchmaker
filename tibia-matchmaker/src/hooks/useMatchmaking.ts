import type { Client } from "@stomp/stompjs";
import { createStompClient } from "../stompClient/StompClient";
import { useEffect, useRef, useState } from "react";
import type { CharType } from "../types/CharType";
import type { PartyType } from "../types/PartyType";

export const useMatchmaking = () => {
  const clientRef = useRef<Client | null>(null);
  const [team, setTeam] = useState<CharType[]>([]);
  const [name] = useState<string>(() => {
    return localStorage.getItem("character") ?? "";
  });

  useEffect(() => {
    const client = createStompClient((char) => {
      setTeam(char);
    }, `/topic/reply/${name}`);
    client.activate();
    clientRef.current = client;

    return () => {
      client.deactivate();
    };
  }, []);

  const searchTeam = (msg: CharType) => {
    clientRef.current?.publish({
      destination: `/app/matchmaker/queue/`,
      body: JSON.stringify(msg),
    });
  };

  const acceptParty = (msg: CharType) => {
    clientRef.current?.publish({
      destination: `/app/matchmaker/accept`,
      body: JSON.stringify(msg),
    });
  };
  return { searchTeam, team, setTeam, acceptParty };
};
