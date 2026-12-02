package pertemuan13;
import java.util.Scanner;
public class SIAKAD25 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    int[][] nilai = new int [4][3];

    for (int i = 0; i < nilai.length; i++) {
        System.out.println("Input nilai mahasiswa ke-" + (i+1));
        double totalperSiswa = 0;

    for (int j = 0; j < nilai[i].length; j++) {
        System.out.print("Nilai mata kuliah " + (j+1) + ": ");
        nilai[i][j] = sc.nextInt();
        totalperSiswa += nilai[i][j];
    }
    System.out.println("Nilai rata-rata: " + totalperSiswa/nilai[i].length);

    }
    System.out.println("\n====================================================");
    System.out.println("Rata-rata nilai setiap mata kuliah: ");

    for (int k = 0; k < nilai[0].length; k++) {
        double totalPerMatkul = 0;

    for (int l = 0; l < nilai.length; l++) {
        totalPerMatkul += nilai[l][k];
    }
    System.out.println("Mata kuliah " + (k + 1) + ": " + totalPerMatkul/nilai.length);
    }

    
    }
}
