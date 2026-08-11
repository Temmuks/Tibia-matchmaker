import { useState } from "react";
import { useParty } from "../hooks/useParty";
import type { CharType } from "../types/CharType";

interface props {
  partyId: string | undefined;
  char: CharType;
}

const AcceptComponent = ({ partyId, char }: props) => {
  const { accepted, acceptParty, declineParty } = useParty(partyId);
  const [clicked, setClicked] = useState(false);

  const handleAccept = () => {
    acceptParty({
      partyId: partyId,
      character: char,
    });
    setClicked(true);
  };
  const handleDecline = () => {
    declineParty({
      partyId: partyId,
      character: char,
    });
    setClicked(true);
  };
  return (
    <div>
      {/* Acceptbutton */}
      {!clicked && (
        <button
          onClick={() => {
            handleAccept();
          }}
        >
          Accept
        </button>
      )}

      {/*Declinebutton*/}
      {!clicked && (
        <button
          onClick={() => {
            handleDecline();
          }}
        >
          Decline
        </button>
      )}

      {/*Party Status*/}
      {accepted.map((c, i) => (
        <div>
          <p>Player: {i + 1} has accepted</p>
        </div>
      ))}
    </div>
  );
};

export default AcceptComponent;
