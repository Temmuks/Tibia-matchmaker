package com.github.Temmuks.tibia_matchmaker_server.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RestController;

import com.github.Temmuks.tibia_matchmaker_server.Dto.CharacterDto;
import com.github.Temmuks.tibia_matchmaker_server.Service.QueueService;

@RestController
public class MatchMakerSocket {

    private QueueService queueService;

    public MatchMakerSocket(QueueService queueService, SimpMessagingTemplate messagingTemplate) {
        this.queueService = queueService;
    }

    @MessageMapping("/matchmaker/queue/${username}")
    @SendTo("/reply/${username}")
    public ResponseEntity<?> Matchmaker (@DestinationVariable String username, @Payload CharacterDto characterDto) {
        System.out.println(1);
        queueService.addToQueue(characterDto);

        try {
            return new ResponseEntity<>(queueService.match(characterDto.getWorld()), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

}
