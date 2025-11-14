import java.io.*;

public class DataStore {
    private static final String FILE = "bank_data.dat";

    public static void save(Bank bank) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(bank);
            System.out.println("Data saved to " + FILE);
        } catch (IOException e) {
            System.out.println("Failed to save data: " + e.getMessage());
        }
    }

    public static Bank load() {
        File f = new File(FILE);
        if (!f.exists()) {
            return new Bank(); // fresh bank
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            Object obj = ois.readObject();
            if (obj instanceof Bank) {
                System.out.println("Data loaded from " + FILE);
                return (Bank) obj;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load data, starting fresh. (" + e.getMessage() + ")");
        }
        return new Bank();
    }
}
