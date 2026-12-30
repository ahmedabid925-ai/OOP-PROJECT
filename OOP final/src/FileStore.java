import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

/** Keeps one list of records in one file, using object serialization. */
public class FileStore<T extends Record> {
    final ArrayList<T> records;
    private final Path file;
    private final String prefix;

    public FileStore(String fileName, String prefix) {
        this.file = Path.of("data", fileName);
        this.prefix = prefix;
        this.records = load();
    }

    @SuppressWarnings("unchecked")
    private ArrayList<T> load() {
        if (!Files.exists(file)) return new ArrayList<>(); // first run
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            return (ArrayList<T>) in.readObject();         // deserialization
        } catch (IOException | ClassNotFoundException e) {
            // stop here, so that we never overwrite a file we could not read
            throw new RuntimeException("Cannot read " + file + ": " + e.getMessage());
        }
    }

    void save() {
        try {
            Files.createDirectories(file.getParent());
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
                out.writeObject(records);                  // serialization
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot save " + file + ": " + e.getMessage());
        }
    }

    /** P0001, P0002, ... (highest number used + 1) */
    String nextId() {
        int highest = 0;
        for (T r : records) highest = Math.max(highest, Integer.parseInt(r.id.substring(1)));
        return String.format("%s%04d", prefix, highest + 1);
    }

    T find(String id) {
        for (T r : records) if (r.id.equals(id)) return r;
        return null;
    }
}
