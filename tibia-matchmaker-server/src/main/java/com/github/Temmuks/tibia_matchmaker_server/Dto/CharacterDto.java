package com.github.Temmuks.tibia_matchmaker_server.Dto;

import java.util.ArrayList;

public class CharacterDto {

    private String character;

    private String guild;

    private String vocation;

    private String world;

    private int level;

    private boolean inParty;

    private PartyDto party;

    private ArrayList<String> partyVocations;

    private boolean inQueue = true;

    public String getGuild() {
        return guild;
    }

    public void setGuild(String guild) {
        this.guild = guild;
    }

    public String getVocation() {
        return vocation;
    }

    public void setVocation(String vocation) {
        this.vocation = vocation;
    }

    public String getWorld() {
        return world;
    }

    public void setWorld(String world) {
        this.world = world;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getCharacter() {
        return character;
    }

    public void setCharacter(String character) {
        this.character = character;
    }

    public PartyDto getParty() {
        return party;
    }

    public void setParty(PartyDto party) {
        this.party = party;
    }

    public boolean isInParty() {
        return inParty;
    }

    public void setInParty(boolean inParty) {
        this.inParty = inParty;
    }

    public ArrayList<String> getPartyVocations() {
        return partyVocations;
    }

    public void setPartyVocations(ArrayList<String> partyVocations) {
        this.partyVocations = partyVocations;
    }

    public boolean isInQueue() {
        return inQueue;
    }

    public void setInQueue(boolean inQueue) {
        this.inQueue = inQueue;
    }

}
