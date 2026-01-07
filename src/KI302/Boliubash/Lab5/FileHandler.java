package KI302.Boliubash.Lab5;
import java.io.*;

public class FileHandler {

    
    public void writeText(String filename, double x, double y) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(String.format("x = %.5f, y = %.5f%n", x, y));
        }
    }

    
    public String readText(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            return reader.readLine();
        }
    }

    
    public void writeBinary(String filename, double x, double y) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(filename))) {
            out.writeDouble(x);
            out.writeDouble(y);
        }
    }

    
    public double[] readBinary(String filename) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(filename))) {
            double x = in.readDouble();
            double y = in.readDouble();
            return new double[]{x, y};
        }
    }
}
