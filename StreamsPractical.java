import java.io.*;

public class StreamsPractical {
    public static void main(String[] args) {
        String text = "Java file handling practical";
        String byteFile = "bytes.dat";
        String textFile = "notes.txt";

        // Byte streams: suitable for binary data
        try (FileOutputStream output = new FileOutputStream(byteFile)) {
            output.write(text.getBytes());
            System.out.println("Wrote bytes to " + byteFile);
        } catch (IOException e) {
            System.out.println("Byte write failed: " + e.getMessage());
        }

        try (FileInputStream input = new FileInputStream(byteFile)) {
            byte[] data = input.readAllBytes(); // Java 9+
            System.out.println("Read bytes: " + new String(data));
        } catch (IOException e) {
            System.out.println("Byte read failed: " + e.getMessage());
        }

        // Character streams: suitable for text
        try (FileWriter writer = new FileWriter(textFile)) {
            writer.write("Java makes text file handling simple.\n");
            writer.write("Numbers: 15 27");
        } catch (IOException e) {
            System.out.println("Text write failed: " + e.getMessage());
        }

        try (FileReader reader = new FileReader(textFile)) {
            char[] buffer = new char[256];
            int count = reader.read(buffer);
            if (count != -1) {
                System.out.println("Text read:\n" + new String(buffer, 0, count));
            }
        } catch (IOException e) {
            System.out.println("Text read failed: " + e.getMessage());
        }

        // StreamTokenizer: reads words and numbers from a character stream
        try (FileReader reader = new FileReader(textFile)) {
            StreamTokenizer tokenizer = new StreamTokenizer(reader);
            while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {
                if (tokenizer.ttype == StreamTokenizer.TT_NUMBER) {
                    System.out.println("Number: " + tokenizer.nval);
                } else if (tokenizer.ttype == StreamTokenizer.TT_WORD) {
                    System.out.println("Word: " + tokenizer.sval);
                }
            }
        } catch (IOException e) {
            System.out.println("Tokenizing failed: " + e.getMessage());
        }
    }
}