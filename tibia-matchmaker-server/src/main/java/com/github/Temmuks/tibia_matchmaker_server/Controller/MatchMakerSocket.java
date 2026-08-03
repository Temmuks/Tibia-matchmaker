package com.github.Temmuks.tibia_matchmaker_server.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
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

    @MessageMapping("/matchmaker/queue/{username}")
    public ResponseEntity<?> Matchmaker (@DestinationVariable String username, @Payload CharacterDto characterDto) {
        queueService.addToQueue(characterDto);

        try {
            List<CharacterDto> match = queueService.match(characterDto);
            for (CharacterDto c : match) {
                messagingTemplate.convertAndSend("/topic/reply/" + c.getCharacter(), match);
            }

            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            messagingTemplate.convertAndSend("/topic/reply" + username, e.getMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        
    }

}
