import java.util.Scanner;
/**
 * 11. Wzorując się na przykładzie 4, napisz program BMI, który po wprowadzeniu przez
 * użytkownika masy w kilogramach oraz wzrostu w metrach obliczy wskaźnik BMI ze
 * wzoru:
 * BMI = masa / (wzrost * wzrost)
 */
public class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj masę ciała (kg): ");
        double m = sc.nextDouble();

        System.out.print("Podaj wzrost (m): ");
        double w = sc.nextDouble();

        double bmi2 = m/(w*w);
        System.out.println("bmi2 = " + bmi2);
        double bmi = Math.round(bmi2 * 100.0) / 100.0;
        System.out.println("=======================================\n");
        System.out.println("Twoje BMI wynosi: " + bmi);

        String kat;
        if (bmi < 16) kat = "Wygodzenie";
        else if (bmi >= 16 && bmi <=16.99) kat = "Wychudzenie";
        else if (bmi >= 17 && bmi <= 18.49) kat = "Niedowaga";
        else if (bmi >= 18.5 && bmi <= 24.99) kat = "pożądana masa ciała";
        else if (bmi >= 25 && bmi <= 29.99) kat = "Nadwaga";
        else if (bmi >= 30 && bmi <= 34.99) kat = "otyłość I stopnia";
        else if (bmi >= 35 && bmi <= 39.99) kat = "otyłość II stopnia (duża)";
        else kat = "otyłość III stopnia (chorobliwa)";

        System.out.println("Kategoria: " + kat);
//        sc.close();
    }
}