import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileSplitter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Input nama file
        System.out.print("Masukkan nama file (\"C:\\Users\\M S I\\Downloads\\data.txt\": ");
        String fileName = input.nextLine();

        // 2. Input jumlah baris per potongan
        System.out.print("Masukkan jumlah baris per bagian: ");
        int linesPerPart = input.nextInt();

        // Queue untuk menyimpan potongan teks
        Queue<String> queue = new LinkedList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            StringBuilder part = new StringBuilder();

            String line;
            int count = 0;
            int partNumber = 1;

            while ((line = reader.readLine()) != null) {
                part.append(line).append("\n");
                count++;

                // Jika jumlah baris mencapai batas → masukkan ke antrian
                if (count == linesPerPart) {
                    queue.add("PART " + partNumber + ":\n" + part.toString());
                    partNumber++;

                    // Reset
                    part.setLength(0);
                    count = 0;
                }
            }

            // Jika ada sisa baris yang belum masuk
            if (count > 0) {
                queue.add("PART " + partNumber + ":\n" + part.toString());
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("File tidak ditemukan atau error membaca file.");
            return;
        }

        // 3. Menampilkan hasil potongan dari Queue
        System.out.println("\n=== HASIL PEMOTONGAN FILE ===");
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
        System.out.println("Working Directory: " + System.getProperty("user.dir"));
    }
}

