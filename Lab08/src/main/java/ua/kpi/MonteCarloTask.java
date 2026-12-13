package ua.kpi;

import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;

public class MonteCarloTask implements Callable<Long> {
    private final long iterations;

    public MonteCarloTask(long iterations) {
        this.iterations = iterations;
    }


    @Override
    public Long call(){
        long counter = 0;
        ThreadLocalRandom random = ThreadLocalRandom.current();

        for(long i = 0; i < iterations; i++){
            double x = random.nextDouble();
            double y = random.nextDouble();

            if (x * x + y * y <= 1){
                counter++;
            }
        }
        return counter;
    }
}
