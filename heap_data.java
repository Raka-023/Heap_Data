import java.util.*;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


// ================= DATA CLASS =================
class Data {
    int id;
    String nama;

    Data(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    @Override
    public String toString() {
        return "(" + id + ", " + nama + ")";
    }
}


public class heap_data{

    // ================= MIN HEAP =================
    static ArrayList<Data> minHeap = new ArrayList<>();

    // ================= MAX HEAP =================
    static ArrayList<Data> maxHeap = new ArrayList<>();


    // ================= FORMAT OUTPUT =================
    public static void printSection(String title) {
        System.out.println("\n=== " + title + " ===");
    }


    // ================= MIN HEAP FUNCTIONS =================
    public static void insertMin(ArrayList<Data> heap, Data data) {

        heap.add(data);

        int index = heap.size() - 1;

   
        while (index > 0 &&
                heap.get((index - 1) / 2).id > heap.get(index).id) {

            Data temp = heap.get(index);

            heap.set(index, heap.get((index - 1) / 2));
            heap.set((index - 1) / 2, temp);

            index = (index - 1) / 2;
        }
    }


    public static Data deleteMin(ArrayList<Data> heap) {

        if (heap.isEmpty()) {
            return null;
        }

        Data root = heap.get(0);

     
        heap.set(0, heap.get(heap.size() - 1));
        heap.remove(heap.size() - 1);


        int index = 0;

        while (true) {

            int left = 2 * index + 1;
            int right = 2 * index + 2;

            int smallest = index;

            if (left < heap.size() &&
                    heap.get(left).id < heap.get(smallest).id) {

                smallest = left;
            }

            if (right < heap.size() &&
                    heap.get(right).id < heap.get(smallest).id) {

                smallest = right;
            }

            if (smallest != index) {

                Data temp = heap.get(index);

                heap.set(index, heap.get(smallest));
                heap.set(smallest, temp);

                index = smallest;

            } else {
                break;
            }
        }

        return root;
    }


    // ================= MAX HEAP FUNCTIONS =================
    public static void insertMax(ArrayList<Data> heap, Data data) {

        heap.add(data);

        int index = heap.size() - 1;

        // heapify-up
        while (index > 0 &&
                heap.get((index - 1) / 2).id < heap.get(index).id) {

            Data temp = heap.get(index);

            heap.set(index, heap.get((index - 1) / 2));
            heap.set((index - 1) / 2, temp);

            index = (index - 1) / 2;
        }
    }


    public static Data deleteMax(ArrayList<Data> heap) {

        if (heap.isEmpty()) {
            return null;
        }

        Data root = heap.get(0);

        heap.set(0, heap.get(heap.size() - 1));
        heap.remove(heap.size() - 1);

        int index = 0;

        while (true) {

            int left = 2 * index + 1;
            int right = 2 * index + 2;

            int largest = index;

            if (left < heap.size() &&
                    heap.get(left).id > heap.get(largest).id) {

                largest = left;
            }

            if (right < heap.size() &&
                    heap.get(right).id > heap.get(largest).id) {

                largest = right;
            }

            if (largest != index) {

                Data temp = heap.get(index);

                heap.set(index, heap.get(largest));
                heap.set(largest, temp);

                index = largest;

            } else {
                break;
            }
        }

        return root;
    }


    // ================= DISPLAY ASCENDING =================
    public static void displayAscending(ArrayList<Data> heap) {

        printSection("ASCENDING DATA (MIN HEAP)");

        if (heap.isEmpty()) {
            System.out.println("Heap kosong!");
            return;
        }

        ArrayList<Data> temp = new ArrayList<>(heap);

        while (!temp.isEmpty()) {

            Data data = deleteMin(temp);

            System.out.println(
                    "ID: " + data.id +
                    " | Nama: " + data.nama
            );
        }
    }


    // ================= DISPLAY DESCENDING =================
    public static void displayDescending(ArrayList<Data> heap) {

        printSection("DESCENDING DATA (MAX HEAP)");

        if (heap.isEmpty()) {
            System.out.println("Heap kosong!");
            return;
        }

        ArrayList<Data> temp = new ArrayList<>(heap);

        while (!temp.isEmpty()) {

            Data data = deleteMax(temp);

            System.out.println(
                    "ID: " + data.id +
                    " | Nama: " + data.nama
            );
        }
    }


    // ================= LOAD EXCEL =================
    public static void loadExcel(String filename) {

        try {

            FileInputStream file = new FileInputStream(filename);

            Workbook workbook = new XSSFWorkbook(file);

            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {

                if (row.getRowNum() == 0) {
                    continue;
                }

                int id = (int) row.getCell(0).getNumericCellValue();

                String nama =
                        row.getCell(1).getStringCellValue();

                Data data = new Data(id, nama);

                insertMin(minHeap, data);
                insertMax(maxHeap, data);
            }

            workbook.close();

            printSection("LOAD DATA");
            System.out.println(
                    "Data berhasil dimasukkan dari Excel!"
            );

        } catch (Exception e) {

            System.out.println(
                    "Error membaca file Excel!"
            );
        }
    }


    // ================= INSERT DATA =================
    public static void insertData(Scanner sc) {

        System.out.print("Masukkan ID   : ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Masukkan Nama : ");
        String nama = sc.nextLine();

        Data data = new Data(id, nama);

        insertMin(minHeap, data);
        insertMax(maxHeap, data);

        printSection("INSERT RESULT");

        System.out.println(
                "Inserted Data : (" +
                data.id + ", " +
                data.nama + ")"
        );
    }


    // ================= DELETE MIN =================
    public static void removeMin() {

        Data data = deleteMin(minHeap);

        printSection("DELETE MIN");

        if (data != null) {

            System.out.println(
                    "Deleted Data : ID " +
                    data.id +
                    " | Nama " +
                    data.nama
            );

        } else {
            System.out.println("Heap kosong!");
        }
    }


    // ================= DELETE MAX =================
    public static void removeMax() {

        Data data = deleteMax(maxHeap);

        printSection("DELETE MAX");

        if (data != null) {

            System.out.println(
                    "Deleted Data : ID " +
                    data.id +
                    " | Nama " +
                    data.nama
            );

        } else {
            System.out.println("Heap kosong!");
        }
    }


    // ================= MAIN PROGRAM =================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== MENU HEAP ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Ascending");
            System.out.println("3. Tampilkan Descending");
            System.out.println("4. Hapus Data Min Heap");
            System.out.println("5. Hapus Data Max Heap");
            System.out.println("6. Input Data dari Excel");
            System.out.println("7. Keluar");

            System.out.print("Pilih menu: ");

            String choice = sc.nextLine();

            if (choice.equals("1")) {

                insertData(sc);

            } else if (choice.equals("2")) {

                displayAscending(minHeap);

            } else if (choice.equals("3")) {

                displayDescending(maxHeap);

            } else if (choice.equals("4")) {

                removeMin();

            } else if (choice.equals("5")) {

                removeMax();

            } else if (choice.equals("6")) {

                System.out.print(
                        "Masukkan nama file Excel: "
                );

                String filename = sc.nextLine();

                loadExcel(filename);

            } else if (choice.equals("7")) {

                System.out.println("\nProgram selesai.");
                break;

            } else {

                System.out.println(
                        "Pilihan tidak valid!"
                );
            }
        }

        sc.close();
    }
}