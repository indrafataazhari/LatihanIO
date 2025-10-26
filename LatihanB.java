package Praktikum5;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class LatihanB {
    public static void main(String[] args) throws IOException {
        // Membuat objek BufferedReader untuk membaca input dari keyboard
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Meminta pengguna memasukkan teks
        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = br.readLine();

        // Memisahkan kata berdasarkan spasi (regex: satu atau lebih spasi)
        String[] kata = kalimat.trim().split("\\s+");

        // Menghitung jumlah kata
        int jumlahKata = (kalimat.trim().isEmpty()) ? 0 : kata.length;

        // Menampilkan hasil
        System.out.println("Jumlah kata: " + jumlahKata);
    }
}