package com.github.Temmuks.tibia_matchmaker_server.Service;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import com.github.Temmuks.tibia_matchmaker_server.Dto.AcceptDeclineInviteDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.CharacterDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.InviteDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.PartyDto;
import com.github.Temmuks.tibia_matchmaker_server.Enum.StatusEnum;

public class PartyService {
    
    private HashMap<UUID, PartyDto> activePartys = new HashMap<>();

    public InviteDto createParty (List<CharacterDto> members) {
        UUID pUuid = UUID.randomUUID();
        HashMap<CharacterDto, StatusEnum> inviteStatusList = new HashMap<>();
        
        for (CharacterDto member : members) {
            inviteStatusList.put(member, StatusEnum.PENDING);
        }

        activePartys.put(pUuid, new PartyDto());

        return new InviteDto(pUuid, inviteStatusList);
    }

    public void removeParty (UUID pUuid) {
        activePartys.remove(pUuid);
    }

    public void acceptedPartyInvite (AcceptDeclineInviteDto invite) {
        PartyDto party = activePartys.get(invite.getPartyId());

        party.addMember(invite.getCharacter());
        party.addExistingVocation(invite.getCharacter().getVocation());

        if (party.getHighestLevel() != 0 || party.getHighestLevel() > invite.getCharacter().getLevel()) {
            party.setHighestLevel(invite.getCharacter().getLevel());
        }

        if (party.getLowestLevel() != 0 || party.getLowestLevel() < invite.getCharacter().getLevel()) {
            party.setLowestLevel(invite.getCharacter().getLevel());
        }
    }

}
