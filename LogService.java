import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
public class LogService {
    private List<String> logs = new ArrayList<>();
    public void addLog(String message) { logs.add(message); }
    public void exportLogs() {
        try (FileWriter fw = new FileWriter("logs.txt")) {
            for (String log : logs) fw.write(log + "\n");
        } catch (Exception ex) { System.out.println("Log export error"); }
    }
}