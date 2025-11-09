package org.example.model;

import java.time.LocalDateTime;

public class Audit {
    private final LocalDateTime time;
    private final String user;
    private final String action;

    public Audit(String user, String action) {
        this.time = LocalDateTime.now();
        this.user = user;
        this.action = action;
    }

}
