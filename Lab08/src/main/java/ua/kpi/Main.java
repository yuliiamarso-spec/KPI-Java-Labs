package ua.kpi;

import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Вкажіть кількість потоків у параметрах запуску програми.");
            return;
        }

        long iterations = 1_000_000_000L;
        int threadCount = Integer.parseInt(args[0]);

        ParallelMonteCarloPi monteCarloPi = new ParallelMonteCarloPi(iterations, threadCount);

        long startTime = System.nanoTime();

        double pi = monteCarloPi.calculatePi();

        long endTime = System.nanoTime();

        double duration = (endTime - startTime) / 1_000_000.0;

        double absoluteError = Math.abs(pi - Math.PI);

        System.out.printf(Locale.US, "PI is %.5f%n", pi);
        System.out.printf("THREADS %d%n", threadCount);
        System.out.printf("ITERATIONS %,d%n", iterations);
        System.out.printf("TIME %.2fms%n", duration);
        System.out.printf(Locale.US, "ABSOLUTE ERROR %.10f%n", absoluteError);
    }
}