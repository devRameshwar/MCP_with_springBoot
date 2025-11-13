package com.usermangment.userEnums;

public enum Status {
    SUCCESS("success"),
    FAILURE("failure");

    private final String description;

    Status(String description) {
        this.description = description;
    }
}
