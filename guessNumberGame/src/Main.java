import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

//        **Soal:**
//        Buat game tebak angka: sistem memilih angka random 1–10.
//
//         - User diberi 3 kali kesempatan (loop).
//         - Jika benar → tampilkan **"Menang"** dan berhenti.
//         - Jika salah semua → tampilkan **"Kalah"**.

        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int angkaAcak = rand.nextInt(10)+1;
        int kesempatan = 3;
        boolean menang = false;

        System.out.println("=== Guess Number Game ===");
        System.out.println("Tebak angka antara 1 sampai 10");
        System.out.println("Kamu punya " + kesempatan + " kesempatan!");

        for (int i = 1; i <= kesempatan; i++) {
            System.out.print("Tebakan ke-" + i + ": ");
            int tebak = input.nextInt();

            if (tebak == angkaAcak) {
                System.out.println("Selamat! Tebakan Kamu Benar!");
                System.out.println("Anda Mendapatkan 1 Buah Mobil IONIQ 5 dari FIFGROUP!");
                menang = true;
                break;
            } else {
                System.out.println("Tebakan Anda Salah!\n");
            }
        }
        // Jika semua tebakan salah
        if (!menang) {
            System.out.println("You Lose! Angka yang benar adalah: " + angkaAcak);
        }

        input.close();
    }
}