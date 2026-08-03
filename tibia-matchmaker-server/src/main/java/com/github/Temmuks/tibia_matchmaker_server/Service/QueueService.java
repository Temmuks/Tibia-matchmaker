package com.github.Temmuks.tibia_matchmaker_server.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;

import com.github.Temmuks.tibia_matchmaker_server.Dto.CharacterDto;

@Service
public class QueueService {

    private HashMap<String, List<CharacterDto>> queueHashMap = new HashMap<>();

    public List<CharacterDto> match (String worldName) throws Exception {
        System.out.println(1);

        List<CharacterDto> characters = queueHashMap.get(worldName);
        System.out.println(characters.size());

        List<CharacterDto> matchableCharacterDtos = characters.stream().filter(c -> c.getLevel() > (c.getLevel() / 2) * 3 && c.getLevel() < (c.getLevel() / 3) * 2 && c.getVocation() != c.getVocation()).toList();

        System.out.println(matchableCharacterDtos.size());

        if (matchableCharacterDtos.size() > 0) {
            return matchableCharacterDtos;
        }

        throw new Exception("Couldn't find any matches");
    }

    public void addToQueue (CharacterDto characterDto) {
        String worldName = characterDto.getWorld();

        if (queueHashMap.containsKey(worldName) && !queueHashMap.get(worldName).contains(characterDto)) {
            queueHashMap.get(worldName).add(characterDto);
        } else if (!queueHashMap.containsKey(worldName)) {
            List<CharacterDto> characters = new ArrayList<>();

            characters.add(characterDto);

            queueHashMap.put(worldName, characters);
        }
    }

    public void removeFromQueue (CharacterDto characterDto) {
        
    }

    public int getQueueSize (String worldname) {
        return queueHashMap.get(worldname).size();
    }

}
