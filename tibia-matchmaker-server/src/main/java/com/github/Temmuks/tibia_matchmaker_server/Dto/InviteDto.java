package com.github.Temmuks.tibia_matchmaker_server.Dto;

import java.util.HashMap;
import java.util.UUID;

import com.github.Temmuks.tibia_matchmaker_server.Enum.StatusEnum;

public class InviteDto {
    
    private UUID partyId;
    private HashMap<CharacterDto, StatusEnum> partyMembers;

    public InviteDto (UUID partyId, HashMap<CharacterDto, StatusEnum> partyMembers) {
        this.partyId = partyId;
        this.partyMembers = partyMembers;
    }

    public UUID getPartyId() {
        return partyId;
    }

    public HashMap<CharacterDto, StatusEnum> getPartyMembers() {
        return partyMembers;
    }

    

}
