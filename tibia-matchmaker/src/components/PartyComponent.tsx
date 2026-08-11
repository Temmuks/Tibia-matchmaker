import { useTeam } from "../hooks/useTeam";
import type { PartyType } from "../types/PartyType";

interface props {
  party: PartyType | undefined;
  searching: boolean;
}
export const PartyComponent = ({ party, searching }: props) => {
  const { team } = useTeam(party?.partyId ?? "");
  return (
    <div className="box">
      <h3>We found a matching party for you!</h3>
      <div>
        {team.map((c) => (
          <div>
            <h4>{c.character}</h4>
            <p>{c.vocation}</p>
            <p>{c.level}</p>
            <p>{c.world}</p>
          </div>
        ))}
      </div>
    </div>
  );
};
