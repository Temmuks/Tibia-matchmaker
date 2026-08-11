package com.github.Temmuks.tibia_matchmaker_server.Service;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.github.Temmuks.tibia_matchmaker_server.Dto.AcceptDeclineInviteDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.CharacterDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.InviteDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.PartyDto;

@Service
public class PartyService {

    private HashMap<UUID, PartyDto> activePartys = new HashMap<>();

    public InviteDto createParty(List<CharacterDto> members) {
        UUID pUuid = UUID.randomUUID();

        PartyDto partyDto = new PartyDto();
        partyDto.setPartySize(members.size());
        activePartys.put(pUuid, partyDto);

        return new InviteDto(pUuid.toString(), members.size());
    }

    public void removeParty(UUID pUuid) {
        activePartys.remove(pUuid);
    }

    public void acceptedPartyInvite(AcceptDeclineInviteDto invite) {
        PartyDto party = activePartys.get(UUID.fromString(invite.getPartyId()));

        party.addMember(invite.getCharacter());
        party.addExistingVocation(invite.getCharacter().getVocation());

        if (party.getHighestLevel() != 0 || party.getHighestLevel() > invite.getCharacter().getLevel()) {
            party.setHighestLevel(invite.getCharacter().getLevel());
        }

        if (party.getLowestLevel() != 0 || party.getLowestLevel() < invite.getCharacter().getLevel()) {
            party.setLowestLevel(invite.getCharacter().getLevel());
        }
    }

    public PartyDto getPartyById(String partyId) {
        return activePartys.get(UUID.fromString(partyId));

    }

}
