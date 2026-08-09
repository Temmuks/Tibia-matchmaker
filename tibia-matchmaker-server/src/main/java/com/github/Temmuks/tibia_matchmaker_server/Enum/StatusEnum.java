package com.github.Temmuks.tibia_matchmaker_server.Enum;

public enum StatusEnum {
    PENDING("Invite Pending"),
    ACCEPTED("Invite Accepted"),
    REJECTED("Invite Rejected");

    private String description;

    private StatusEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    
}
