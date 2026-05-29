/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author WINDOWS 11
 */

    import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class NamaMahasiswa {
    public static void main(String[] args) {
        ArrayList<String> mahasiswaList = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== SISTEM MANAJEMEN & PENGURUTAN MAHASISWA ===");
            System.out.println("1. Tambah Nama Mahasiswa");
            System.out.println("2. Hapus/Keluarkan Nama Mahasiswa");
            System.out.println("3. Tampilkan Daftar Mahasiswa Saat Ini");
            System.out.println("4. Urutkan dengan Bubble Sort");
            System.out.println("5. Urutkan dengan Selection Sort");
            System.out.println("6. Urutkan dengan Insertion Sort");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu (1-7): ");
            
            pilihan = input.nextInt();
            input.nextLine(); // Membersihkan buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama mahasiswa baru: ");
                    String namaBaru = input.nextLine();
                    mahasiswaList.add(namaBaru);
                    System.out.println("nama"  + namaBaru + " berhasil ditambahkan.");
                    break;

                case 2:
                    if (mahasiswaList.isEmpty()) {
                        System.out.println(" Daftar kosong! Tidak ada mahasiswa yang bisa dihapus.");
                    } else {
                        System.out.println("Daftar Mahasiswa:");
                        for (int i = 0; i < mahasiswaList.size(); i++) {
                            System.out.println((i + 1) + ". " + mahasiswaList.get(i));
                        }
                        System.out.print("Masukkan nomor mahasiswa yang ingin dihapus: ");
                        int nomorHapus = input.nextInt();
                        if (nomorHapus > 0 && nomorHapus <= mahasiswaList.size()) {
                            String dihapus = mahasiswaList.remove(nomorHapus - 1);
                            System.out.println("nama"  + dihapus + " berhasil dihapus dari daftar.");
                        } else {
                            System.out.println("Nomor tidak valid.");
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- DAFTAR MAHASISWA AKTIF ---");
                    tampilkanList(mahasiswaList);
                    break;

                case 4:
                    eksekusiSort(mahasiswaList, "Bubble Sort");
                    break;

                case 5:
                    eksekusiSort(mahasiswaList, "Selection Sort");
                    break;

                case 6:
                    eksekusiSort(mahasiswaList, "Insertion Sort");
                    break;

                case 7:
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 7);

        input.close();
    }

    // Method pembantu untuk menampilkan ArrayList
    public static void tampilkanList(ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("[ Belum ada data mahasiswa ]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    // Method jembatan agar data asli di ArrayList tidak rusak saat disortir
    public static void eksekusiSort(ArrayList<String> list, String jenisSort) {
        if (list.isEmpty()) {
            System.out.println(" Tidak ada data untuk diurutkan!");
            return;
        }
        
        // Konversi ArrayList ke Array String biasa agar proses swap lebih mudah dipahami
        String[] arr = list.toArray(new String[0]);
        System.out.println("\n--- PROSES " + jenisSort.toUpperCase() + " ---");
        System.out.println("Data Awal: " + Arrays.toString(arr));

        if (jenisSort.equals("Bubble Sort")) {
            bubbleSort(arr);
        } else if (jenisSort.equals("Selection Sort")) {
            selectionSort(arr);
        } else if (jenisSort.equals("Insertion Sort")) {
            insertionSort(arr);
        }

        System.out.println("Hasil Akhir Terurut: " + Arrays.toString(arr));
    }

    // BUBBLE SORT
    public static void bubbleSort(String[] arr) {
        int n = arr.length;
        int step = 1;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Membandingkan string secara alfabetis menggunakan compareTo
                if (arr[j].compareToIgnoreCase(arr[j + 1]) > 0) {
                    // Tukar posisi
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            System.out.println("Tahap " + (step++) + ": " + Arrays.toString(arr));
        }
    }

    //  SELECTION SORT
    public static void selectionSort(String[] arr) {
        int n = arr.length;
        int step = 1;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].compareToIgnoreCase(arr[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            // Tukar elemen terkecil yang ditemukan dengan elemen ke-i
            String temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
            
            System.out.println("Tahap " + (step++) + ": " + Arrays.toString(arr));
        }
    }

    // INSERTION SORT
    public static void insertionSort(String[] arr) {
        int n = arr.length;
        int step = 1;
        for (int i = 1; i < n; ++i) {
            String key = arr[i];
            int j = i - 1;

            // Geser elemen yang lebih besar dari key ke posisi depan
            while (j >= 0 && arr[j].compareToIgnoreCase(key) > 0) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
            
            System.out.println("Tahap " + (step++) + ": " + Arrays.toString(arr));
        }
    }
}