import java.util.Scanner;

public class tgs_week9 {

    static double luasPersegiPanjang(double panjang, double lebar) {
        return panjang * lebar;
    }
    static double kelilingPersegiPanjang(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }
    static double celsiusKeFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }
    static double celsiusKeKelvin(double celsius) {
        return celsius + 273.15;
    }
    static double celsiusKeReamur(double celsius) {
        return celsius * 4 / 5;
    }




    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("---PERSEGI PANJANG---");
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        System.out.println("Luas: " + luasPersegiPanjang(panjang, lebar));
        System.out.println("Keliling: " + kelilingPersegiPanjang(panjang, lebar));

        System.out.println("---KONVERSI SUHU---");
        System.out.print("Masukkan suhu Celsius: ");
        double celsius = input.nextDouble();

        System.out.println("Fahrenheit: " + celsiusKeFahrenheit(celsius));
        System.out.println("Kelvin: " + celsiusKeKelvin(celsius));
        System.out.println("Reamur: " + celsiusKeReamur(celsius));

        input.close();
    }
}