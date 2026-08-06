import { useState } from "react";
import type { CharType } from "../types/CharType";
import { useMatchmaking } from "../hooks/useMatchmaking";
import "../App.css";

interface props {
  char: CharType;
  onRefresh: (character: string) => void;
  updateSearchVocations(vocation: string, e: any): void;
}

const Matchmaking = ({ char, onRefresh, updateSearchVocations }: props) => {
  const { team, searchTeam, setTeam, acceptParty } = useMatchmaking();
  const [searching, setSearching] = useState(false);

  const vocations = ["Knight", "Sorcerer", "Druid", "Monk", "Paladin"];

  const handleSearch = () => {
    searchTeam(char);
    setSearching(true);
    console.log("this is your team: " + team);
  };

  const handleOnAccept = () => {
    setSearching(false);
    acceptParty(char);
  };

  return (
    <div>
      <h1>Welcome to Tibia-Matchmaking</h1>
      <button
        onClick={() => {
          localStorage.removeItem("character");

          window.location.href = "/";
        }}
      >
        Change character
      </button>
      <div>
        <button
          onClick={() => {
            onRefresh(char.character);
          }}
        >
          Refresh
        </button>
        <h3>Charactername: {char.character}</h3>
        <h4>Vocation: {char.vocation}</h4>
        <h4>Level: {char.level}</h4>
        <h4>World: {char.world}</h4>
        <h4>Guild: {char.guild}</h4>
      </div>
      <div>
        {vocations
          .filter((v) => v !== char.vocation.split(" ")[1])
          .map((v) => (
            <p>
              {v}{" "}
              <input
                type="checkbox"
                value={v}
                key={v}
                checked={char.partyVocations.includes(v)}
                onChange={(e) => {
                  updateSearchVocations(v, e);
                }}
              />
            </p>
          ))}
      </div>
      <button
        onClick={() => {
          handleSearch();
        }}
      >
        Find Teamhunt
      </button>

      {(team?.length ?? 0) == 0 && !searching ? (
        <div></div>
      ) : (team?.length ?? 0) === 0 && searching ? (
        <div>Searching for team</div>
      ) : (
        <div className="box">
          <h3>We found a matching party for you!</h3>
          {team.map((c) => (
            <div>
              <h4>{c.character}</h4>
              <p>{c.vocation}</p>
              <p>{c.level}</p>
              <p>{c.world}</p>
            </div>
          ))}
          <button
            onClick={() => {
              handleOnAccept();
            }}
          >
            Accept
          </button>
        </div>
      )}
    </div>
  );
};

export default Matchmaking;
