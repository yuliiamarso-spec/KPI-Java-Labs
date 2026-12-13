package ua.kpi;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ParallelMonteCarloPi {
    private final long iterations;
    private final int threadCount;

    public ParallelMonteCarloPi(long iterations, int threadCount){
        this.iterations = iterations;
        this.threadCount = threadCount;
    }

    public double calculatePi(){
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        try {
            List<Future<Long>> futures = new ArrayList<>();

            long oneTaskIterations = iterations / threadCount;
            long remainder = iterations % threadCount;

            for (int i = 0; i < threadCount; i++) {
                long taskIterations = oneTaskIterations;

                if (i < remainder) {
                    taskIterations++;
                }

                MonteCarloTask task = new MonteCarloTask(taskIterations );

                futures.add(executor.submit(task));
            }

            long totalCounter = 0;

            for (Future<Long> f : futures) {
                totalCounter += f.get();
            }

            double pi = (4.0 * totalCounter) / iterations;

            return pi;
        }

        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Обчислення перервано", e);
        }

        catch (ExecutionException e) {
            throw new RuntimeException("Помилка виконання задачі", e);
        }

        finally {
            executor.shutdown();
        }
    }
}
