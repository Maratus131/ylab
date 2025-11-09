package org.example.service;

import org.example.model.Audit;

import java.util.ArrayList;
import java.util.List;

public class AuditService {
    private final List<Audit> audits = new ArrayList<>();

    public void record(String user, String action) {
        audits.add(new Audit(user, action));
    }

    public void showAll() {
        audits.forEach(System.out::println);
    }
}
