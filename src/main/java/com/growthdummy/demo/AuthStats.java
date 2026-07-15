package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 5). */
public final class AuthStats {

    private AuthStats() {
    }

    public static int count(List<Auth> items) {
        return items == null ? 0 : items.size();
    }
}
