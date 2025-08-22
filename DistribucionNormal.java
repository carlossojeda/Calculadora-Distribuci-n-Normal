import java.util.Scanner;

public class DistribucionNormal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Idioma
        System.out.println("Select one language \n 1: English \n 2: Spanish");
        int language = sc.nextInt();

        System.out.println(language == 1 ? "Enter your values N(μ, σ)" : "Ingresa los valores N(μ, σ)");
        double mu = sc.nextDouble();
        double sigma = sc.nextDouble();

        if (sigma == 0) {
            System.out.println(language == 1 ? "Error, sigma must be greater than 0" : "Error, sigma debe ser mayor a 0");
            return;
        }

        System.out.println(language == 1 ? "Enter lower x:" : "Ingresa el valor de x inferior:");
        double x1 = sc.nextDouble();

        System.out.println(language == 1 ? "Enter upper x:" : "Ingresa el valor de x superior:");
        double x2 = sc.nextDouble();

        // Graficar
        DistributionNormalGrafica.show(mu, sigma, x1, x2);
    }

    // Aproximación de la función error (Abramowitz y Stegun)
    public static double erf(double x) {
        double a1 = 0.254829592;
        double a2 = -0.284496736;
        double a3 = 1.421413741;
        double a4 = -1.453152027;
        double a5 = 1.061405429;
        double p  = 0.3275911;

        int sign = (x < 0) ? -1 : 1;
        x = Math.abs(x);

        double t = 1.0 / (1.0 + p * x);
        double y = 1.0 - (((((a5 * t + a4) * t) + a3) * t + a2) * t + a1) * t * Math.exp(-x * x);

        return sign * y;
    }
}
