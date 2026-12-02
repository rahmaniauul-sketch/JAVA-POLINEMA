package pertemuan13;
import java.util.Scanner;
public class tugas1p13 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double rata, ratakeseluruhan;
    int [][] survei = new int[10][6];
    int [] totalpertanyaan = new int [6];
    double [] ratapertanyaan = new double[6];
    double totalkeseluruhan = 0;
    for (int i = 0; i < survei.length; i++) {
        int total = 0;
        System.out.println("Responden ke " + (i + 1));
        for (int j = 0; j < survei[i].length; j++) {
            int angkasurvei;
            do {
            System.out.print("Pertanyaan " + (j+1) + ": ");
            angkasurvei = sc.nextInt();
            if (angkasurvei >5 || angkasurvei <1) {
            System.out.println("Masukkan input ulang");
                }
            } while (angkasurvei >5 || angkasurvei <1);
            survei [i][j] = angkasurvei;
            total += survei[i][j];
            totalpertanyaan [j] += survei[i][j];
            totalkeseluruhan += survei[i][j];
        }
        rata = (double)total/survei[i].length;
        System.out.println("Rata-rata responden : " + rata);
    }
    for (int k = 0; k < ratapertanyaan.length; k++) {
        ratapertanyaan [k] = (double) totalpertanyaan [k]/survei.length;
        System.out.println("Rata pertanyaan " + (k+ 1) + ": " + ratapertanyaan[k]);
    }
    ratakeseluruhan = totalkeseluruhan/(survei.length * survei[0].length);
    System.out.println("Rata keseluruhan : " +  ratakeseluruhan);
    }
}
