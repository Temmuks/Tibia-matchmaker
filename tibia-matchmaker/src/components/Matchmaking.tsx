import React from "react";
import type { CharType } from "../types/charType";

interface props {
  char: CharType;
  onRefresh: (character: string) => void;
}

const Matchmaking = (props: props) => {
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
      </div>
      <button>Find Teamhunt</button>
    </div>
  );
};

export default Matchmaking;
