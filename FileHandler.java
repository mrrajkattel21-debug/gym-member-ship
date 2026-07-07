import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "membership_data.txt";

    public static ArrayList<Membership> loadFromFile() {
        ArrayList<Membership> list = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                Membership member = parseMembership(line);
                if (member != null) {
                    list.add(member);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        
        return list;
    }

    private static Membership parseMembership(String line) {
        try {
            if (line.contains("Basic =")) {
                // Parse basic member
                // Format: Basic =  Name : name, Fee: fee, Duration: duration, Type: type, Sessions: sessions
                String[] parts = line.split(", ");
                String name = extractValue(parts[0], "Name : ");
                double fee = Double.parseDouble(extractValue(parts[1], "Fee: "));
                int duration = Integer.parseInt(extractValue(parts[2], "Duration: "));
                String type = extractValue(parts[3], "Type: ");
                int sessions = Integer.parseInt(extractValue(parts[4], "Sessions: "));
                
                return new BasicMember(name, fee, duration, type, sessions);
            } else if (line.contains("Premium =")) {
                // Parse premium member
                // Format: Premium =  Name, Fee: fee, Duration: duration, Type: type, Trainer Slots: slots
                String[] parts = line.split(", ");
                String name = extractValue(parts[0], "Name");
                double fee = Double.parseDouble(extractValue(parts[1], "Fee: "));
                int duration = Integer.parseInt(extractValue(parts[2], "Duration: "));
                String type = extractValue(parts[3], "Type: ");
                int slots = Integer.parseInt(extractValue(parts[4], "Trainer Slots: "));
                
                return new PremiumMembership(name, fee, duration, type, slots);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return null;
    }

    private static String extractValue(String part, String key) {
        int index = part.indexOf(key);
        if (index != -1) {
            return part.substring(index + key.length()).trim();
        }
        return "";
    }
}
