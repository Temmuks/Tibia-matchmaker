package com.github.Temmuks.tibia_matchmaker_server.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.github.Temmuks.tibia_matchmaker_server.Dto.CharacterDto;

@Service
public class QueueService {

    private HashMap<String, List<CharacterDto>> queueHashMap = new HashMap<>();

    public List<CharacterDto> match (CharacterDto character) throws Exception {
        List<CharacterDto> characters = queueHashMap.get(character.getWorld());

        if (character.isInParty()) {
            List<CharacterDto> matchableCharacterDtos = characters.stream()
                .filter(c -> c.getCharacter() != character.getCharacter())
                .filter(c -> c.getLevel() < (character.getLevel() / 2) * 3 || c.getLevel() > (character.getLevel() / 3) * 2)
                .filter(c -> character.getParty().getReqiureVocation().contains(c.getVocation()))
                .filter(c -> !c.isInParty() && character.getParty().getReqiureVocation().contains(c.getVocation()))
                .filter(c -> c.isInQueue())
                .collect(Collectors.toList());

            if (matchableCharacterDtos.size() > 0) {
                for (CharacterDto members : character.getParty().getMembers()) {
                    matchableCharacterDtos.add(members);
                }
                return matchableCharacterDtos;
            }
        }

        List<CharacterDto> matchableCharacterDtos = characters.stream()
            .filter(c -> c.getCharacter() != character.getCharacter())
            .filter(c -> c.getLevel() < (character.getLevel() / 2) * 3 || c.getLevel() > (character.getLevel() / 3) * 2)
            .filter(c -> c.getPartyVocations().contains(character.getVocation().length() > 8 ? character.getVocation().split(" ")[1] : character.getVocation()))
            .filter(c -> c.getPartyVocations().size() == character.getPartyVocations().size())
            .filter(c -> 
                character.getPartyVocations().stream().filter(
                    x -> x.equals(c.getVocation())).collect(Collectors.toList())
                    .equals(c.getPartyVocations().stream().filter(
                        x -> x.equals(character.getVocation())).collect(Collectors.toList()))
            )
            .filter(c -> c.isInQueue())
            .collect(Collectors.toList());

        if (matchableCharacterDtos.size() > 0 && matchableCharacterDtos.size() >= character.getPartyVocations().size()) {
            matchableCharacterDtos.add(character);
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
