import java.util.Scanner;

public class Task2 {
   public static void main(String[] args) {

       Scanner imput = new Scanner(System.in);

       System.out.println("---Anbar Məhsulunun Kod Çevrilməsi---");
       System.out.print("Anbar kodunu daxil edin:");

       char kod_herfi = imput.next().charAt(1);
       int ascii_deyeri = (int) kod_herfi;
       int tehlukesizlik_kodu = ascii_deyeri / 32 - 10;

       System.out.println("Orijinal simvol:" + kod_herfi);
       System.out.println("ASCİİ dəyəri:" + ascii_deyeri);
       System.out.println("Təhlükəsizlik kodu:" + tehlukesizlik_kodu);




   }
}
