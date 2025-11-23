import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {

        Scanner imput = new Scanner(System.in);


        System.out.print("Toplam saniyeni daxil ediln:");
        long tompal_saniye = imput.nextLong();
        int saat = (int) tompal_saniye /3600;
        double qaliq_saniye = tompal_saniye % 3600;
        int deqiqe = (int) qaliq_saniye / 60;
        int saniye = (int) qaliq_saniye - deqiqe * 60;


        System.out.println("Toplam saniye:" + tompal_saniye);
        System.out.println("Saat:" + saat);
        System.out.println("Deqiqe:" + deqiqe);
        System.out.println("Saniye:" + saniye);
        System.out.println("Saat:" + "0" + saat +":" + "0" + deqiqe + ":" + saniye);

//        System.out.println(saat + ":" + deqiqe + ":" + saniye); optinal

    }
}