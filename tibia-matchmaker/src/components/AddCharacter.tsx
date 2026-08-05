import { useState } from "react";
import Api from "../data/api";
import Matchmaking from "./Matchmaking";

const AddCharacter = () => {
  const [name, setName] = useState("Character Name");
  const [character, setCharacter] = useState<string>(() => {
    return localStorage.getItem("character") ?? "";
  });
  const [level, setLevel] = useState(0);
  const [world, setWorld] = useState("no world found");
  const [vocation, setVocation] = useState("");
  const [guild, setGuild] = useState("");
  const [partyVocations, setPartyVocations] = useState<string[]>([]);

  async function handleCharacterAdd(name: string): Promise<void> {
    console.log("THIS IS MY NAME:" + " " + name);

    const data = await Api.getCharacter(name);

    const characterData = data.character.character;

    setCharacter(characterData.name);
    setLevel(characterData.level);
    setWorld(characterData.world);
    setVocation(characterData.vocation);
    setGuild(characterData.guild.name);
    localStorage.setItem("character", characterData.name);
    window.dispatchEvent(new Event("storage"));
  }

  if (!character)
    return (
      <>
        <h1>Welcome to Tibia-Matchmaking</h1>
        <input
          type="text"
          placeholder="Character Name"
          value={name}
          onChange={(e) => {
            setName(e.target.value);
          }}
        />
        <button
          onClick={() => {
            handleCharacterAdd(name);
          }}
        >
          Add Character
        </button>
      </>
    );

  return (
    <Matchmaking
      char={{ character, vocation, level, world, guild, partyVocations }}
      onRefresh={() => handleCharacterAdd(character)}
      updateSearchVocations={(vocation: string, e: any) => {
        setPartyVocations((prev) => e.target.checked ? [...prev, vocation] : prev.filter((item) => item !== vocation));
      }}
    />
  );
};

export default AddCharacter;
