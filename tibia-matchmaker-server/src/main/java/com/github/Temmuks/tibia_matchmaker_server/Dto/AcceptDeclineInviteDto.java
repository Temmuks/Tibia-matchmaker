package com.github.Temmuks.tibia_matchmaker_server.Dto;

import java.util.UUID;

public class AcceptDeclineInviteDto {

    private String partyId;
    private CharacterDto character;

    public String getPartyId() {
        return partyId;
    }

    public void setPartyId(String partyId) {
        this.partyId = partyId;
    }

    public CharacterDto getCharacter() {
        return character;
    }

    public void setCharacter(CharacterDto character) {
        this.character = character;
    }

}
