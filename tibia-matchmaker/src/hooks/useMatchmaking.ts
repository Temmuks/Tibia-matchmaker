import { useEffect, useState } from "react";
import type { CharType } from "../types/CharType";
import type { PartyType } from "../types/PartyType";
import { sendMessage, subscribe } from "../stompClient/stomp";

export const useMatchmaking = () => {
  const [team, setTeam] = useState<CharType[]>([]);
  const [name] = useState<string>(() => {
    return localStorage.getItem("character") ?? "";
  });
  const [party, setParty] = useState<PartyType>();

  useEffect(() => {
    const unsubscribe = subscribe((p) => {
      setParty(p);
    }, `/topic/reply/${name}`);

    return () => {
      unsubscribe();
    };
  }, []);

  const searchTeam = (msg: CharType) => {
    sendMessage("/app/matchmaker/queue/", JSON.stringify(msg));
  };

  return { searchTeam, team, setTeam, party, setParty };
};
