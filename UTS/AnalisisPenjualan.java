/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author WINDOWS 11
 */
public class AnalisisPenjualan {
       
    public static void main(String[] args) {
        // Nama-nama produk
        String[] produk = {"Kopi", "Susu", "Roti"};
        String[] hari = {"Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min"};

        //  Menyimpan data penjualan dalam array 2 dimensi (3 produk x 7 hari)
        int[][] penjualan = {
            {10, 15, 12, 8, 20, 25, 30}, // Penjualan Kopi
            {5,  8,  7,  6, 12, 15, 18}, // Penjualan Susu
            {12, 14, 10, 11, 15, 22, 25}  // Penjualan Roti
        };

        //  Menampilkan seluruh data dalam bentuk tabel
        System.out.println("=== TABEL DATA PENJUALAN MINIMARKET ===");
        System.out.print("Produk\t\t");
        for (String h : hari) {
            System.out.print(h + "\t");
        }
        System.out.println("Total");
        System.out.println("-----------------------------------------------------------------");

        // Variabel untuk melacak produk dengan penjualan tertinggi
        String produkTertinggi = "";
        int totalTertinggi = -1;

        for (int i = 0; i < penjualan.length; i++) {
            System.out.print(produk[i] + "\t\t");
            
            //  Menghitung total penjualan tiap produk
            int totalProduk = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                System.out.print(penjualan[i][j] + "\t");
                totalProduk += penjualan[i][j];
            }
            System.out.println(totalProduk);

            //  Menentukan produk dengan penjualan tertinggi
            if (totalProduk > totalTertinggi) {
                totalTertinggi = totalProduk;
                produkTertinggi = produk[i];
            }
        }
        
        System.out.println("-----------------------------------------------------------------");
        // Menampilkan hasil produk terlaris
        System.out.println("\n=== PRODUK PENJUALAN TERTINGGI ===");
        System.out.println("Produk Terlaris : " + produkTertinggi + " dengan total " + totalTertinggi + " item.");
    }
}