import { useEffect, useState } from "react";
import type { CharType } from "../types/CharType";
import { useMatchmaking } from "../hooks/useMatchmaking";
import "../App.css";
import AcceptComponent from "./AcceptComponent";
import { PartyComponent } from "./PartyComponent";
import { useTeam } from "../hooks/useTeam";

interface props {
  char: CharType;
  onRefresh: (character: string) => void;
  updateSearchVocations(vocation: string, e: any): void;
}

const Matchmaking = ({ char, onRefresh, updateSearchVocations }: props) => {
  const { searchTeam, party } = useMatchmaking();
  const [searching, setSearching] = useState(false);

  const vocations = ["Knight", "Sorcerer", "Druid", "Monk", "Paladin"];

  const handleSearch = () => {
    searchTeam(char);
    setSearching(true);
  };

  useEffect(() => {
    onRefresh(char.character);
  });

  return (
    <div>
      <h1>{party?.partyId}</h1>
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
        {/* Character information */}
        <h3>Charactername: {char.character}</h3>
        <h4>Vocation: {char.vocation}</h4>
        <h4>Level: {char.level}</h4>
        <h4>World: {char.world}</h4>
        <h4>Guild: {char.guild}</h4>
      </div>
      {/* Vocations to match with */}
      <div>
        <strong>Choose the vocations you want to match with</strong>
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
      {/* Searchbutton */}
      <button
        onClick={() => {
          handleSearch();
        }}
      >
        Find Teamhunt
      </button>
      {party?.partyId && (
        <AcceptComponent partyId={party.partyId} char={char} />
      )}
      {party?.partyId && <PartyComponent party={party} searching={searching} />}
    </div>
  );
};

export default Matchmaking;
