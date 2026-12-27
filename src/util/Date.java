package util;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public final class Date {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    public static String format(LocalDate d) { return d.format(FORMAT); }
}
