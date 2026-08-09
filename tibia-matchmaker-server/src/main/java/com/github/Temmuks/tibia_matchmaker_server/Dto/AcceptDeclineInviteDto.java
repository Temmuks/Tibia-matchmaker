package com.github.Temmuks.tibia_matchmaker_server.Dto;

import java.util.UUID;

public class AcceptDeclineInviteDto {
    
    private UUID partyId;
    private CharacterDto character;
    public UUID getPartyId() {
        return partyId;
    }
    public void setPartyId(UUID partyId) {
        this.partyId = partyId;
    }
    public CharacterDto getCharacter() {
        return character;
    }
    public void setCharacter(CharacterDto character) {
        this.character = character;
    }

    

}
