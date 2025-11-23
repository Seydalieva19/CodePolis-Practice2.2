import java.util.Scanner;

public class Task4 {
   public static void main(String[] args) {

       Scanner imput = new Scanner(System.in);

       System.out.println("---Kompound Faiz Hesablanması---");

       System.out.print("Esas meblegi daxil edin:");
       double esas_mebleg = imput.nextDouble();

       System.out.print("Illik faiz derecesini daxil edin(%):");
       double illik_faiz_derecesi = imput.nextDouble();

       System.out.print("Illerin sayini daxil edin:");
       double illerin_sayi = imput.nextDouble();


       double yekun_mebleg = esas_mebleg * Math.pow((1+illik_faiz_derecesi / 100) ,illerin_sayi);
       int yekun_beleg_int = (int) Math.round(yekun_mebleg);



       System.out.println("---Neticeler---");
       System.out.println("Ilkin beleg:" + esas_mebleg);
       System.out.println("Faiz derecesi(%):" + illik_faiz_derecesi);
       System.out.println("Illerin sayi:" + illerin_sayi);
       System.out.println("yekun mebleg:" + yekun_mebleg);
       System.out.println("Yuvarlaqlaşdırılmış Yekun Mebleg:" + yekun_beleg_int);




    }
}
