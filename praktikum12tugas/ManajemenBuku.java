/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum12tugas;

/**
 *
 * @author Asus
 */

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Buku implements Serializable {
    public String judul;
    public String pengarang;
    public int tahunTerbit;

    public Buku(String judul, String pengarang, int tahunTerbit) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("Judul        : " + judul);
        System.out.println("Pengarang    : " + pengarang);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }
}

public class ManajemenBuku {
    private static final String FILE_TEXT = "buku.txt";
    private static final String FILE_SER = "buku.ser";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Buku> daftarBuku = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\n=== SISTEM MANAJEMEN BUKU ===");
            System.out.println("1. Tambah Buku (File I/O)");
            System.out.println("2. Simpan Objek Buku (Serialisasi)");
            System.out.println("3. Tampilkan Buku dari buku.txt");
            System.out.println("4. Tampilkan Buku dari buku.ser");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Judul: ");
                    String judul = input.nextLine();
                    System.out.print("Pengarang: ");
                    String pengarang = input.nextLine();
                    System.out.print("Tahun Terbit: ");
                    int tahun = input.nextInt();
                    input.nextLine();

                    Buku bukuBaru = new Buku(judul, pengarang, tahun);
                    daftarBuku.add(bukuBaru);
                    simpanKeFileTeks(bukuBaru);

                    System.out.println("Buku berhasil ditambahkan dan disimpan ke buku.txt");
                    break;

                case 2:
                    simpanKeFileSer(daftarBuku);
                    System.out.println("Daftar buku berhasil disimpan ke buku.ser");
                    break;

                case 3:
                    System.out.println("\n=== Daftar Buku dari buku.txt ===");
                    bacaFileTeks();
                    break;

                case 4:
                    System.out.println("\n=== Daftar Buku dari buku.ser ===");
                    bacaFileSer();
                    break;

                case 5:
                    running = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        input.close();
    }

    // ------------------ FILE TXT (I/O) ------------------
    private static void simpanKeFileTeks(Buku buku) {
        try (FileWriter fw = new FileWriter(FILE_TEXT, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write("---- Buku ----\n");
            bw.write("Judul: " + buku.judul + "\n");
            bw.write("Pengarang: " + buku.pengarang + "\n");
            bw.write("Tahun Terbit: " + buku.tahunTerbit + "\n\n");

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis ke buku.txt");
        }
    }

    private static void bacaFileTeks() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_TEXT))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca buku.txt");
        }
    }

    // ------------------ SERIALISASI ------------------
    private static void simpanKeFileSer(ArrayList<Buku> daftarBuku) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_SER))) {
            oos.writeObject(daftarBuku);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis ke buku.ser");
        }
    }

    private static void bacaFileSer() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_SER))) {
            ArrayList<Buku> bukuList = (ArrayList<Buku>) ois.readObject();

            for (Buku b : bukuList) {
                b.tampilkanInfo();
                System.out.println();
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Terjadi kesalahan saat membaca buku.ser");
        }
    }
}
