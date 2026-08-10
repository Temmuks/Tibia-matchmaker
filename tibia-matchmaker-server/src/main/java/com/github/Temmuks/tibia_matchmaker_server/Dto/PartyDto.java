package com.github.Temmuks.tibia_matchmaker_server.Dto;

import java.util.ArrayList;
import java.util.List;


public class PartyDto {

    private List<CharacterDto> members = new ArrayList<>();
    private int partySize;

    private int highestLevel = 0;
    private int lowestLevel = 0;

    private List<String> reqiureVocation = new ArrayList<>();
    private List<String> exsitingVocation = new ArrayList<>();

    public List<CharacterDto> getMembers() {
        return members;
    }
    public void setMembers(List<CharacterDto> members) {
        this.members = members;
    }

    public void addMember (CharacterDto character) {
        members.add(character);
    }

    public int getPartySize() {
        return partySize;
    }

    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }

    public int getHighestLevel() {
        return highestLevel;
    }

    public void setHighestLevel(int highestLevel) {
        this.highestLevel = highestLevel;
    }

    public int getLowestLevel() {
        return lowestLevel;
    }

    public void setLowestLevel(int lowestLevel) {
        this.lowestLevel = lowestLevel;
    }

    public List<String> getReqiureVocation() {
        return reqiureVocation;
    }

    public void setReqiureVocation(List<String> reqiureVocation) {
        this.reqiureVocation = reqiureVocation;
    }

    public List<String> getExsitingVocation() {
        return exsitingVocation;
    }

    public void setExsitingVocation(List<String> exsitingVocation) {
        this.exsitingVocation = exsitingVocation;
    }

    public void addExistingVocation (String vocation) {
        exsitingVocation.add(vocation);
    }
}
