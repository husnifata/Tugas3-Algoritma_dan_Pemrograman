import java.util.Scanner;

public class GajiKaryawan{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int [] gaji = {5000000, 6500000, 9500000};
        int [] lembur = {30,32,34,36,38};
 
        String golongan ;
        int jamLembur;

        int gajiPokok = 0;
        int persenLembur = 0;
        double gajiLembur;
        double totalPenghasilan;

        System.out.println("Masukkan Golongan (A/B/C): ");
        golongan = input.next().toUpperCase();

        System.out.println("Masukkan Jam Lembur: ");
        if (!input.hasNextInt()) {
            System.out.println("Input harus berupa angka!");
            return;
        }
        jamLembur = input.nextInt();

        if (golongan.equals("A")) {
            gajiPokok = gaji[0];
        } else if (golongan.equals("B")) {
            gajiPokok = gaji[1];
        } else if (golongan.equals("C")) {
            gajiPokok = gaji[2];
        } else {
            System.out.println("Golongan yang anda masukkan tidak valid!");
            return;
        }

        if (jamLembur == 0) {
            persenLembur = 0;
        }else if(jamLembur == 1) {
            persenLembur = lembur[0];
        } else if (jamLembur == 2) {
            persenLembur = lembur[1];
        } else if (jamLembur == 3) {
            persenLembur = lembur[2];
        } else if (jamLembur == 4) {
            persenLembur = lembur[3];
        } else if (jamLembur >= 5) {
            persenLembur = lembur[4];
        } else {
            System.out.println("Input jam lembur yang anda masukkan salah!");
            return;
        }

        gajiLembur = gajiPokok * persenLembur / 100.0;
        totalPenghasilan = gajiPokok + gajiLembur;

        System.out.println("\n======= HASIL ========");
        System.out.println("Golongan            : " + golongan);
        System.out.println("Gaji pokok          : Rp " + gajiPokok);
        System.out.println("Jam lembur          : " + jamLembur);
        System.out.println("Persen lembur       : " + persenLembur + "%");
        System.out.println("Gaji lembur         : Rp " + (int) gajiLembur);
        System.out.println("Total penghasilan   : Rp " + (int) totalPenghasilan); //100000

        input.close();
    }
}