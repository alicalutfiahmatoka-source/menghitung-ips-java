package menghitungips;

import java.util.Scanner;

public class Menghitungips {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah mata kuliah: ");
        int jumlah = input.nextInt();
        input.nextLine(); 

        double totalMutu = 0;
        int totalSks = 0;

        for (int i = 1; i <= jumlah; i++) {

            System.out.println("\nMata kuliah ke-" + i);

            System.out.print("Nama MK: ");
            String nama = input.nextLine(); 

            System.out.print("SKS: ");
            int sks = input.nextInt();
            input.nextLine(); // 

            System.out.print("Nilai huruf: ");
            String nilai = input.nextLine();

            double bobot = 0;

            if(nilai.equals("A")) bobot = 4.0;
            else if(nilai.equals("A-")) bobot = 3.7;
            else if(nilai.equals("B+")) bobot = 3.3;
            else if(nilai.equals("B")) bobot = 3.0;
            else if(nilai.equals("B-")) bobot = 2.7;
            else if(nilai.equals("C+")) bobot = 2.3;
            else if(nilai.equals("C")) bobot = 2.0;
            else if(nilai.equals("D")) bobot = 1.0;
            else bobot = 0.0;

            double mutu = bobot * sks;

            totalMutu += mutu;
            totalSks += sks;
        }

        double ips = totalMutu / totalSks;

        System.out.println("\nTotal SKS: " + totalSks);
        System.out.printf("IPS Semester: %.2f\n", ips);

        input.close();
    }
}