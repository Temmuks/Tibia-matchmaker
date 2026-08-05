import React, { useState } from "react";
import type { CharType } from "../types/CharType";
import { useMatchmaking } from "../hooks/useMatchmaking";
import "../App.css";

interface props {
  char: CharType;
  onRefresh: (character: string) => void;
}

const Matchmaking = (props: props) => {
  const { team, searchTeam, setTeam } = useMatchmaking();
  const [searching, setSearching] = useState(false);

  const handleSearch = () => {
    searchTeam(props.char);
    setSearching(true);
    console.log("this is your team: " + team);
  };

  const handleOnAccept = () => {
    setSearching(false);
    setTeam([]);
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
            props.onRefresh(props.char.character);
          }}
        >
          Refresh
        </button>
        <h3>Charactername: {props.char.character}</h3>
        <h4>Vocation: {props.char.vocation}</h4>
        <h4>Level: {props.char.level}</h4>
        <h4>World: {props.char.world}</h4>
        <h4>Guild: {props.char.guild}</h4>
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
