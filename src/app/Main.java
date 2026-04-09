package app;

public class Main {

    private static final double CONV_K = 1.60934;

    public static void main(String[] args) {
        System.out.println("Converter App for miles <-> kilometers.");

        double miles = 5;
        double kms = 10;

        double kilometers = convMilesToKm(miles);
        double milesResult = convKmToMiles(kms);

        System.out.printf("%.2f miles = %.2f km%n", miles, kilometers);
        System.out.printf("%.2f km = %.2f miles%n", kms, milesResult);
    }

    private static double convMilesToKm(double miles) {
        return miles * CONV_K;
    }

    private static double convKmToMiles(double kms) {
        return kms / CONV_K;
    }
}