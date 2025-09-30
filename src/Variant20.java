import java.lang.Math;

public class Variant20 {

    // Функція
    public static double F(double x1, double x2, double x3) {
        return 11 * x1 * x1 + 9 * x2 * x2 + 9 * x3 * x3 +
                9 * x1 * x3 - 7 * x2 - 10 * Math.atan(x3 - x2);
    }

    // Чисельна часткова похідна (центральна різниця)
    public static double partialDerivative(int varIndex, double x1, double x2, double x3) {
        double h = 1e-6; // дуже малий крок
        double f1, f2;

        switch (varIndex) {
            case 1: // ∂F/∂x1
                f1 = F(x1 + h, x2, x3);
                f2 = F(x1 - h, x2, x3);
                return (f1 - f2) / (2 * h);

            case 2: // ∂F/∂x2
                f1 = F(x1, x2 + h, x3);
                f2 = F(x1, x2 - h, x3);
                return (f1 - f2) / (2 * h);

            case 3: // ∂F/∂x3
                f1 = F(x1, x2, x3 + h);
                f2 = F(x1, x2, x3 - h);
                return (f1 - f2) / (2 * h);

            default:
                throw new IllegalArgumentException("Індекс має бути 1, 2 або 3");
        }
    }

    public static void main(String[] args) {
        // Значення
        double x1 = 0.112, x2 = 1.112, x3 = 2.112;
        int N = 20;   // номер варіанту

        // --- Варіант A ---
        int n = 4;
        int a_m = 1;
        double delta = 0.5 * a_m * Math.pow(10, -(n - 1)); // відносна похибка аргументів
        double dx1_A = x1 * delta;
        double dx2_A = x2 * delta;
        double dx3_A = x3 * delta;

        // --- Варіант B ---
        double dx1_B = N * Math.pow(10, -3);
        double dx2_B = dx1_B;
        double dx3_B = dx1_B;

        // Значення функції
        double F_val = F(x1, x2, x3);

        // Часткові похідні (рахуються автоматично)
        double d1 = partialDerivative(1, x1, x2, x3);
        double d2 = partialDerivative(2, x1, x2, x3);
        double d3 = partialDerivative(3, x1, x2, x3);

        // Похибки
        double absF_A = Math.abs(d1) * dx1_A + Math.abs(d2) * dx2_A + Math.abs(d3) * dx3_A;
        double relF_A = absF_A / Math.abs(F_val);

        double absF_B = Math.abs(d1) * dx1_B + Math.abs(d2) * dx2_B + Math.abs(d3) * dx3_B;
        double relF_B = absF_B / Math.abs(F_val);

        // Вивід
        System.out.println("F(x1,x2,x3) = " + F_val);

        System.out.println("\nЧасткові похідні (чисельно):");
        System.out.println("dF/dx1 = " + d1);
        System.out.println("dF/dx2 = " + d2);
        System.out.println("dF/dx3 = " + d3);

        System.out.println("\n--- Варіант A ---");
        System.out.println("Delta=" + delta);
        System.out.println("Δx1 = " + dx1_A + "  Δx2 = " + dx2_A + "  Δx3 = " + dx3_A);
        System.out.println("ΔF = " + absF_A + "   δF = " + (relF_A * 100) + " %");

        System.out.println("\n--- Варіант B ---");
        System.out.println("Δx1 = Δx2 = Δx3 = " + dx1_B);
        System.out.println("ΔF = " + absF_B + "   δF = " + (relF_B * 100) + " %");
    }
}
