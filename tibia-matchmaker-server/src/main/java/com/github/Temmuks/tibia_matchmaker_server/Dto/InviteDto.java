package com.github.Temmuks.tibia_matchmaker_server.Dto;

public class InviteDto {
    
    private String partyId;
    private int partySize;

    public InviteDto (String partyId, int partySize) {
        this.partyId = partyId;
        this.partySize = partySize;
    }

    public int getPartySize() {
        return partySize;
    }

    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }

    public String getPartyId() {
        return partyId;
    }

}
