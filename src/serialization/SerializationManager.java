package serialization;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class SerializationManager<T> {
    private final Path file;
    public SerializationManager(String name) { file = Paths.get("data", name); }

    /** A missing file means no records. A damaged file is backed up and the app stops. */
    @SuppressWarnings("unchecked")
    public List<T> load() {
        if (!Files.exists(file)) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            return (List<T>) in.readObject();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            try { Files.copy(file, Paths.get(file + ".bak"), StandardCopyOption.REPLACE_EXISTING); }
            catch (IOException ignored) { }
            throw new IllegalStateException("Cannot read " + file + " (backup: " + file + ".bak)", e);
        }
    }

    /** Writes a temporary file first, so a failed save cannot destroy old data. */
    public void save(List<T> items) {
        try {
            Files.createDirectories(file.getParent());
            Path tmp = Paths.get(file + ".tmp");
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(tmp))) {
                out.writeObject(new ArrayList<>(items));
            }
            Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("Save failed: " + e.getMessage(), e);
        }
    }
}
