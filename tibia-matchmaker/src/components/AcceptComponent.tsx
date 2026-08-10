import { useParty } from "../hooks/useParty";
import type { CharType } from "../types/CharType";

interface props {
  partyId: string | undefined;
  char: CharType;
}

const AcceptComponent = ({ partyId, char }: props) => {
  const { accepted, acceptParty } = useParty(partyId);

  const handleAccept = () => {
    acceptParty({
      partyId: partyId,
      character: char,
    });
  };
  return (
    <div>
      <button
        onClick={() => {
          handleAccept();
        }}
      >
        Accept
      </button>
      {accepted.map((c, i) => (
        <div>
          <p>Player: {i + 1} has accepted</p>
        </div>
      ))}
    </div>
  );
};

export default AcceptComponent;
