package com.github.Temmuks.tibia_matchmaker_server.Controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RestController;

import com.github.Temmuks.tibia_matchmaker_server.Dto.AcceptDeclineInviteDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.CharacterDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.InviteDto;
import com.github.Temmuks.tibia_matchmaker_server.Dto.PartyDto;
import com.github.Temmuks.tibia_matchmaker_server.Service.PartyService;
import com.github.Temmuks.tibia_matchmaker_server.Service.QueueService;

@RestController
public class MatchMakerSocket {

    private QueueService queueService;
    private SimpMessagingTemplate messagingTemplate;
    private PartyService partyService;

    public MatchMakerSocket(QueueService queueService, SimpMessagingTemplate messagingTemplate,
            PartyService partyService) {
        this.queueService = queueService;
        this.messagingTemplate = messagingTemplate;
        this.partyService = partyService;
    }

    @MessageMapping("/matchmaker/queue/")
    public void Matchmaker(@Payload CharacterDto characterDto) {
        queueService.addToQueue(characterDto);

        try {
            List<CharacterDto> match = queueService.match(characterDto);
            InviteDto invites = partyService.createParty(match);

            for (CharacterDto character : match) {
                character.setInQueue(false);
                messagingTemplate.convertAndSend("/topic/reply/" + character.getCharacter(), invites);
            }
        } catch (Exception e) {
            messagingTemplate.convertAndSend("/topic/reply" + characterDto.getCharacter(), e.getMessage());
        }

    }

    @MessageMapping("/matchmaker/accept")
    public void Accept(@Payload AcceptDeclineInviteDto invite) {
        partyService.acceptedPartyInvite(invite);
        System.out.println(invite.getPartyId());
        HashMap<String, String> test = new HashMap<>();
        test.put("Status", "Accepted");
        messagingTemplate.convertAndSend("/topic/party/" + invite.getPartyId(), test);
        PartyDto party = partyService.getPartyById(invite.getPartyId());
        System.out.println("Did everyone accept? " + (party.getMembers().size() == party.getPartySize()));
        if (party.getMembers().size() == party.getPartySize()) {
            System.out.println(party);
            messagingTemplate.convertAndSend("/topic/team/" + invite.getPartyId(), party.getMembers());
        }
    }

}
