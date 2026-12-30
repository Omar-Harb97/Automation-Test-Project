package support;

import java.util.UUID;

/** Synthetic, unique data for public demonstration sites only. */
public final class TestData {
    private TestData() {}

    private static String id() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }

    public static String username() {
        return "qa" + id();
    }

    public static String email() {
        return username() + "@example.com";
    }

    public static String password() {
        return "Qa!" + id() + "9";
    }
}
