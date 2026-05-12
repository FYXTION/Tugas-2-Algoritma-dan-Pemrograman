package algoritmaDanPemrograman;

import java.util.Scanner;

public class tugas2 {
    public static void main (String [] args) {
    	Scanner input = new Scanner(System.in);
    	
    	System.out.println("=======================================");
    	System.out.println("           PROGRAM SLIP GAJI           ");
    	System.out.println("=======================================");

    	// Input data
    	System.out.print("Masukan golongan (A/B/C): ");
    	char golongan = input.next().toUpperCase().charAt(0);
    	System.out.print("Masukan jam lembur: ");
    	int jamLembur = input.nextInt();
    	
    	double gajiPokok = 0;
    	double gajiLembur = 0;
    	
    	// menentukan gaji pokok
    	if (golongan == 'A') {
    		gajiPokok = 5000000;
    	}
    	else if (golongan == 'B') {
    		gajiPokok = 6500000;
    	}
    	else if (golongan == 'C') {
    		gajiPokok = 9000000;
    	}
    	else {
    		System.out.println("\nGolongan tidak valid");
    		return;
    	}
    	
    	// meghitung gaji lembur
    	if (jamLembur == 1) {
    		gajiLembur = gajiPokok * 0.3;
    	}
    	else if (jamLembur == 2) {
    		gajiLembur = gajiPokok * 0.32;
    	}
    	else if (jamLembur == 3) {
    		gajiLembur = gajiPokok * 0.34;
    	}
    	else if (jamLembur == 4) {
    		gajiLembur = gajiPokok * 0.36;
    	}
    	else if (jamLembur >= 5) {
    		gajiLembur = gajiPokok * 0.38;
    	}
    	
    	// Total penghasilan
    	double totalPenghasilan = gajiPokok + gajiLembur;
    	
    	// Output slip gaji
    	System.out.println("\n=======================================");
    	System.out.println("               SLIP GAJI               ");
        System.out.println("=======================================");
        System.out.printf("%-25s : %c%n", "golongan", golongan);
        System.out.printf("%-25s : %d Jam%n", "Jam Lembur", jamLembur);
        System.out.println("---------------------------------------");
        System.out.printf("%-25s : Rp %, .0f%n", "Gaji Pokok", gajiPokok);
        System.out.printf("%-25s : Rp %, .0f%n", "Gaji Lembur", gajiLembur);
        System.out.println("---------------------------------------");
        System.out.printf("%-25s : Rp %, .0f%n", "Total Penghasilan", totalPenghasilan);
        System.out.println("=======================================");
        System.out.println("       Terima Kasih Telah Bekerja      ");
        System.out.println("=======================================");
        
        input.close();
    }
}










