/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author WINDOWS 11
 */
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class AntrianRestoran {
    public static void main(String[] args) {
        Queue<String> daftarPesanan = new LinkedList<>();
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== SISTEM ANTREAN RESTORAN ===");
            System.out.println("1. Tambah Pesanan Baru");
            System.out.println("2. Lihat Daftar Antrean");
            System.out.println("3. Panggil / Proses Pesanan Pertama");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            
            pilihan = input.nextInt();
            input.nextLine(); // Membersihkan sisa karakter Newline (\n)

            switch (pilihan) {
                case 1:
                    //  Menambahkan data pesanan pelanggan oleh user
                    System.out.print("Masukkan nama pelanggan & pesanan: ");
                    String pesananBaru = input.nextLine();
                    daftarPesanan.add(pesananBaru);
                    System.out.println("✓ Berhasil menambahkan: " + pesananBaru);
                    break;

                case 2:
                    //  Menampilkan daftar antrean saat ini
                    System.out.println("\n--- DAFTAR ANTREAN SAAT INI ---");
                    tampilkanAntrean(daftarPesanan);
                    break;

                case 3:
                    // Memproses / memanggil pesanan pertama
                    System.out.println("\n--- MEMPROSES ANTREAN ---");
                    if (!daftarPesanan.isEmpty()) {
                        String diproses = daftarPesanan.poll(); // Mengambil dan menghapus nomor 1
                        System.out.println("PANGGILAN: " + diproses + " silakan ambil pesanan Anda!");
                    } else {
                        System.out.println("Antrean kosong! Tidak ada pesanan untuk diproses.");
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihan != 4);

        input.close();
    }

    // Method pembantu untuk menampilkan daftar antrean
    public static void tampilkanAntrean(Queue<String> antrean) {
        if (antrean.isEmpty()) {
            System.out.println("[ Antrean Kosong ]");
        } else {
            int nomor = 1;
            for (String pesanan : antrean) {
                System.out.println(nomor + ". " + pesanan);
                nomor++;
            }
        }
    }
}