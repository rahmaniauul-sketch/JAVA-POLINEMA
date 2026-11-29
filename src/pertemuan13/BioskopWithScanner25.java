package pertemuan13;
import java.util.Scanner;
public class BioskopWithScanner25 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String [][] penonton = new String[4][2];

        while (true) { 
            System.out.print("Masukkan menu : ");
            menu = sc.nextInt();
            while (menu == 1) {
                System.out.print("Masukkan nama :");;
                nama = sc.next();
                System.out.print("Masukkan baris :");
                baris = sc.nextInt();
                System.out.print("Masukkan kolom :");
                kolom = sc.nextInt();
                sc.nextLine();

                if ((baris > 4|| baris <=0) ||( kolom > 2 || kolom <=0)) {
                    System.out.println("Input tidak sesuai");;
                    
                }else {
                if (penonton[baris-1][kolom-1] != null) {
                    System.out.println("Kursi sudah terisi. Silahkan input yang lain");
                }else{
                penonton[baris-1][kolom-1] = nama;

                System.out.print("Input penonton lainnya? (y/n): ");
                pilihan = sc.nextLine();
                
                
                if (pilihan.equalsIgnoreCase("n")) {
                    break;
                }
            }
        }
    }
            if(menu == 2) {
            for (int i = 0; i < penonton.length; i++) {
            System.out.print("Baris ke-" + (i + 1) + ": ");
                for (int j = 0; j < penonton[i].length; j++) {
                    String kursi = penonton[i][j] == null ? "***" : penonton[i][j];
                    System.out.print(kursi + "\t");
                }
                System.out.println();
                }
            }
            if (menu == 3){
                break;
            }           
        }
    
    }
    }
    


