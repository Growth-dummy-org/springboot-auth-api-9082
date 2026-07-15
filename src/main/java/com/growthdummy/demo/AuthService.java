package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Auth> items = new ArrayList<>();
    private long seq = 0;

    public List<Auth> findAll() {
        return items;
    }

    public Auth create(String name) {
        Auth item = new Auth(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Auth item) {
        System.out.println("created auth " + item.getId());
    }
}
