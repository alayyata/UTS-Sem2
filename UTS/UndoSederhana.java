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
import java.util.Stack;

public class UndoSederhana {
    public static void main(String[] args) {
        //  Membuat stack untuk menyimpan aksi
        Stack<String> stackAksi = new Stack<>();
        Scanner input = new Scanner(System.in);

        //  PUSH: Meminta user menginputkan 5 aksi
        System.out.println("=== INPUT 5 AKSI ANDA ===");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Masukkan aksi ke-" + i + ": ");
            String aksi = input.nextLine();
            stackAksi.push(aksi); // Menyimpan input ke dalam stack
        }
        
        System.out.println("\nSemua aksi tersimpan: " + stackAksi);

        // POP: Melakukan Undo (membatalkan 2 aksi terakhir)
        System.out.println("\n--- PROSES UNDO ---");
        System.out.println("Undo: " + stackAksi.pop()); // Menghapus aksi ke-5
        System.out.println("Undo: " + stackAksi.pop()); // Menghapus aksi ke-4

        // Menampilkan sisa aksi di dalam stack
        System.out.println("\nSisa aksi sekarang: " + stackAksi);
        
        input.close(); // Menutup scanner
    }
}
