package util;
public final class ValidationUtil {
    public static void check(boolean ok, String message) {
        if (!ok) throw new IllegalArgumentException(message);
    }
    public static void required(String... values) {
        for (String v : values) check(v != null && !v.isBlank(), "Please fill in all required fields.");
    }
    public static boolean isEmail(String s) { return s.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+"); }
}
