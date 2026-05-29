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

public class HargaToko {
    public static void main(String[] args) {
        ArrayList<Double> daftarHarga = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        int pilihan;

        //  Mengisi minimal 10 data harga awal secara otomatis (Default Data)
        daftarHarga.addAll(Arrays.asList(
            50000.0, 15000.0, 125000.0, 45000.0, 75000.0, 
            20000.0, 99000.0, 10000.0, 35000.0, 60000.0
        ));

        do {
            System.out.println("\n=== SISTEM MANAJEMEN HARGA TOKO ONLINE ===");
            System.out.println("1. Tampilkan Daftar Harga Saat Ini");
            System.out.println("2. Tambah Data Harga Baru ");
            System.out.println("3. Hapus Data Harga");
            System.out.println("4. Urutkan Harga (Termurah -> Termahal)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- DAFTAR HARGA DI DATABASE ---");
                    tampilkanHarga(daftarHarga);
                    break;

                case 2:
                    System.out.print("Masukkan nominal harga baru (Rp): ");
                    double hargaBaru = input.nextDouble();
                    if (hargaBaru >= 0) {
                        daftarHarga.add(hargaBaru);
                        System.out.println("Harga Rp " + hargaBaru + " berhasil ditambahkan.");
                    } else {
                        System.out.println("Harga tidak boleh minus!");
                    }
                    break;

                case 3:
                    if (daftarHarga.isEmpty()) {
                        System.out.println(" Database kosong! Tidak ada harga yang bisa dihapus.");
                    } else {
                        tampilkanHarga(daftarHarga);
                        System.out.print("Masukkan nomor urut harga yang ingin dihapus: ");
                        int indexHapus = input.nextInt();
                        if (indexHapus > 0 && indexHapus <= daftarHarga.size()) {
                            double dihapus = daftarHarga.remove(indexHapus - 1);
                            System.out.println("Harga Rp " + dihapus + " berhasil dihapus.");
                        } else {
                            System.out.println(" Nomor tidak valid.");
                        }
                    }
                    break;

                case 4:
                    if (daftarHarga.size() < 2) {
                        System.out.println("Minimal harus ada 2 data harga untuk diurutkan!");
                    } else {
                        // Konversi ArrayList ke Array primitive double untuk proses sorting
                        double[] arrHarga = new double[daftarHarga.size()];
                        for (int i = 0; i < daftarHarga.size(); i++) {
                            arrHarga[i] = daftarHarga.get(i);
                        }

                        //  Menampilkan data SEBELUM sorting
                        System.out.println("\n=== PROSES SELECTION SORT ===");
                        System.out.println("Data SEBELUM Sorting: " + Arrays.toString(arrHarga));

                        // Jalankan fungsi sorting
                        selectionSort(arrHarga);

                        // Menampilkan data SESUDAH sorting
                        System.out.println("Data SESUDAH Sorting: " + Arrays.toString(arrHarga));
                        
                        // Perbarui data di database utama dengan data yang sudah terurut
                        daftarHarga.clear();
                        for (double harga : arrHarga) {
                            daftarHarga.add(harga);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Terima kasih! Program toko online selesai.");
                    break;

                default:
                    System.out.println(" Pilihan menu tidak valid.");
            }
        } while (pilihan != 5);

        input.close();
    }

    // Method pembantu untuk menampilkan daftar harga dengan format rapi
    public static void tampilkanHarga(ArrayList<Double> list) {
        if (list.isEmpty()) {
            System.out.println("[ Belum ada data harga ]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. Rp %,.2f\n", (i + 1), list.get(i));
            }
            System.out.println("Total item: " + list.size());
        }
    }

    // Algoritma Urut Selection Sort
    public static void selectionSort(double[] arr) {
        int n = arr.length;
        int tahap = 1;

        for (int i = 0; i < n - 1; i++) {
            int indexTerkecil = i;

            // Mencari harga paling murah dari sisa data yang belum terurut
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[indexTerkecil]) {
                    indexTerkecil = j; // Simpan posisi harga yang lebih murah
                }
            }

            // Tukar harga terkecil yang ditemukan dengan elemen di baris depan (posisi i)
            double temp = arr[indexTerkecil];
            arr[indexTerkecil] = arr[i];
            arr[i] = temp;

            // Menampilkan jejak proses pemindahan per langkah
            System.out.println("Langkah " + (tahap++) + ": " + Arrays.toString(arr));
        }
        System.out.println("---------------------------------------");
    }
}