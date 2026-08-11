import { useEffect, useState } from "react";
import type { CharType } from "../types/CharType";
import { subscribe } from "../stompClient/stomp";

export const useTeam = (party: string) => {
  const [team, setTeam] = useState<CharType[]>([]);

  useEffect(() => {
    const partySubscribe = subscribe((t) => {
      setTeam(t);
    }, `/topic/team/${party}`);
    return () => {
      partySubscribe();
    };
  }, []);

  return { team };
};
