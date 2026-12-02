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
                System.out.print("Masukkan nama :");;
                nama = sc.next();
                System.out.print("Masukkan baris :");
                baris = sc.nextInt();
                System.out.print("Masukkan kolom :");
                kolom = sc.nextInt();
                sc.nextLine();

                

                System.out.print("Input penonton lainnya? (y/n): ");
                pilihan = sc.nextLine();
                
                
                if (pilihan.equalsIgnoreCase("n")) {
                    break;
                }
            }
        }
    
    }
    
    


