import java.util.Scanner;

public class BelanjaBarangDaffa {

    public static void main(String[] args) {

        // Membuat objek Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // --- Barang Pertama ---
        System.out.println("--- Masukkan Barang Pertama ---");
        System.out.print("Masukkan nama barang pertama: ");
        String namaBarang1 = input.nextLine();

        System.out.print("Masukkan harga barang pertama: ");
        // Menggunakan double untuk harga sesuai instruksi
        double hargaBarang1 = input.nextDouble();
        // Membersihkan buffer input setelah nextDouble()
        input.nextLine(); 

        // --- Barang Kedua ---
        System.out.println("\n--- Masukkan Barang Kedua ---");
        System.out.print("Masukkan nama barang kedua: ");
        String namaBarang2 = input.nextLine();

        System.out.print("Masukkan harga barang kedua: ");
        double hargaBarang2 = input.nextDouble();

        // Menampilkan informasi barang yang telah diinput
        System.out.println("\n==================================");
        System.out.println("Informasi Belanjaan Harian Anda");
        System.out.println("==================================");

        System.out.println("Barang yang dibeli: " + namaBarang1 + " dan " + namaBarang2);
        System.out.println("Harga: " + hargaBarang1 + " dan " + hargaBarang2);
        
        // Menutup objek Scanner
        input.close();
    }
}