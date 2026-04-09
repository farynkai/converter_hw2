package app;

public class Main {

    private static final double CONV_K = 1.60934;

    public static void main(String[] args) {
        System.out.println("Converter App for miles <-> kilometers.");

        double miles = 5;

        double kilometers = convMilesToKm(miles);

        System.out.println(miles + " miles = " + kilometers + " km");
    }

    private static double convMilesToKm(double miles) {
        return miles * CONV_K;
    }
}