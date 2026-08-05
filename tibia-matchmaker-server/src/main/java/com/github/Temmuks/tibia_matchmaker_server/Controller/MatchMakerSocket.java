package com.github.Temmuks.tibia_matchmaker_server.Controller;

import java.util.List;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RestController;

import com.github.Temmuks.tibia_matchmaker_server.Dto.CharacterDto;
import com.github.Temmuks.tibia_matchmaker_server.Service.QueueService;

@RestController
public class MatchMakerSocket {

    private QueueService queueService;
    private SimpMessagingTemplate messagingTemplate;

    public MatchMakerSocket(QueueService queueService, SimpMessagingTemplate messagingTemplate) {
        this.queueService = queueService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/matchmaker/queue/")
    public void Matchmaker (@Payload CharacterDto characterDto) {
        queueService.addToQueue(characterDto);

        try {
            List<CharacterDto> match = queueService.match(characterDto);
            for (CharacterDto c : match) {
                c.setInQueue(false);
                messagingTemplate.convertAndSend("/topic/reply/" + c.getCharacter(), match);
            }

        } catch (Exception e) {
            messagingTemplate.convertAndSend("/topic/reply" + characterDto.getCharacter(), e.getMessage());
        }
        
    }

    @MessageMapping("/matchmaker/accept")
    public void Accept (@Payload List<CharacterDto> cList) {
        
    }

}
