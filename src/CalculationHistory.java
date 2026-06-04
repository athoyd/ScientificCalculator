import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CalculationHistory implements Serializable {
    private static final long serialVersionUID = 1L;
    private final List<String> history = new ArrayList<>();

    // Add a new entry to the history
    public void addEntry(String operation, String result) {
        history.add(operation + " = " + result);
    }

    // Retrieve the current history
    public List<String> getHistory() {
        return new ArrayList<>(history); // Return a copy to ensure immutability
    }

    // Save history to a file
    public void saveHistory(String filePath) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(history);
        }
    }

    // Load history from a file
    @SuppressWarnings("unchecked")
    public void loadHistory(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            Object obj = in.readObject();
            if (obj instanceof List<?>) {
                history.clear();
                history.addAll((List<String>) obj);
            } else {
                throw new ClassCastException("Deserialized object is not a List<String>");
            }
        }
    }
}
