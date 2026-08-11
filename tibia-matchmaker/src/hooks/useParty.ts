import { useEffect, useState } from "react";
import type { PartyType } from "../types/PartyType";
import { sendMessage, subscribe } from "../stompClient/stomp";

export const useParty = (party: string | undefined) => {
  const [accepted, setAccepted] = useState<String[]>([]);
  useEffect(() => {
    const unsubscribe = subscribe((p) => {
      console.log(p);
      if (p.Status === "Accepted") {
        setAccepted((prev) => [...prev, p.Status]);
      }
    }, `/topic/party/` + party);

    return () => {
      unsubscribe();
    };
  });
  const acceptParty = (msg: PartyType) => {
    sendMessage("/app/matchmaker/accept", JSON.stringify(msg));
  };

  const declineParty = (msg: PartyType) => {
    sendMessage("/app/matchmaker/decline", JSON.stringify(msg));
  };

  return { acceptParty, accepted, declineParty };
};
