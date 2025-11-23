import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        Scanner imput = new Scanner(System.in);

        System.out.println("---International Shipping Valuation---");
        System.out.print("Enter the length(cm):");
        double length = imput.nextDouble();

        System.out.print("Enter the width(cm):");
        double width = imput.nextDouble();

        System.out.print("Enter the height(cm):");
        double height = imput.nextDouble();


        double objectVolume = length * width * height;
        double volumeWeight = objectVolume / 6000;
        double finalPrice = volumeWeight * 1.5;


        System.out.println("---Calcualation Ressult---");
        System.out.println("Object volume (cm^3): " + objectVolume + " cm^3");
        System.out.println("Volume weight(kg): " + volumeWeight);
        System.out.println("Final price:" + "$" + finalPrice );






    }
}
