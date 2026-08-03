import type { Client } from "@stomp/stompjs";
import { createStompClient } from "../stompClient/StompClient";
import { useEffect, useRef, useState } from "react";
import type { CharType } from "../types/CharType";
import Api from "../data/api";

export const useMatchmaking = () => {
  const clientRef = useRef<Client | null>(null);
  const [team, setTeam] = useState<CharType[]>([]);
  const [name, setName] = useState<string>(() => {
    return localStorage.getItem("character") ?? "";
  });

  useEffect(() => {
    const client = createStompClient((char) => {
      console.log(char)
      setTeam((prev) => [...prev, char]);
    }, `/topic/reply/${name}`);
    client.activate();
    clientRef.current = client;

    return () => {
      client.deactivate();
    };
  }, []);

  const searchTeam = (msg: CharType) => {
    console.log(msg)
    clientRef.current?.publish({
      destination: `/app/matchmaker/queue/${name}`,
      body: JSON.stringify(msg),
    });
  };
  return { searchTeam, team };
};
