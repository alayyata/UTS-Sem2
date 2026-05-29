/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author WINDOWS 11
 */

    import java.util.Scanner;
    public class DenahKelas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Ukuran array 2 dimensi 5x5
        int[][] denah = new int[5][5];
        
        System.out.println("=== PROGRAM PENGELOLAAN DENAH KELAS ===");
        System.out.println("Masukkan status untuk setiap kursi (0 untuk kosong, 1 untuk terisi):");
        
        // Input data kursi oleh user
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Baris " + (i + 1) + ", Kolom " + (j + 1) + " : ");
                    int status = input.nextInt();
                    
                    if (status == 0 || status == 1) {
                        denah[i][j] = status;
                        break;
                    } else {
                        System.out.println("Input salah! Harap masukkan angka 0 atau 1 saja.");
                    }
                }
            }
        }
        // Menampilkan denah kursi
        System.out.println("\n=== DENAH TEMPAT DUDUK KELAS ===");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(denah[i][j] + " ");
            }
            System.out.println();
        }
        // Menghitung jumlah kursi kosong (0) dan terisi (1)
        int kursiKosong = 0;
        int kursiTerisi = 0;
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (denah[i][j] == 0) {
                    kursiKosong++;
                } else if (denah[i][j] == 1) {
                    kursiTerisi++;
                }
            }
        }
        // Menampilkan hasil perhitungan
        System.out.println("\n=== STATISTIK KURSI ===");
        System.out.println("Jumlah kursi terisi : " + kursiTerisi);
        System.out.println("Jumlah kursi kosong : " + kursiKosong);
        
        input.close();
    }
}