package org.example;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

import static java.lang.Math.random;

public class PiCalc extends Thread {

    public static final long trials = 100000000;


    private long trials_thread;

    private long counter_inside;

    public void setTrials_thread(long trials_thread) {
        this.trials_thread = trials_thread;
    }

    public void run() {

        double x;
        double y;

        for (int i = 0; i < trials_thread; i++) {
            x = ThreadLocalRandom.current().nextDouble();
            y = ThreadLocalRandom.current().nextDouble();


            if (x * x + y * y < 1) {
                counter_inside++;
            }

        }
        long end = System.currentTimeMillis();


    }

    public void getCounter_inside(long counter_inside) {
        this.counter_inside = counter_inside;
    }

    public static void main(String[] args) {
        long counter = 0;
        long beginSingle = System.currentTimeMillis();

        double x;
        double y;

        for (int i = 0; i < trials; i++) {
            x = ThreadLocalRandom.current().nextDouble();
            y = ThreadLocalRandom.current().nextDouble();

            if (x * x + y * y < 1) {
                counter++;
            }

        }
        long endSingle = System.currentTimeMillis();

        System.out.println("pi=" + ((double) counter / trials) * 4);
        System.out.println("Time taken single thread: " + (endSingle - beginSingle) + "ms");


        for (int i = 2; i < 16; i++) {
            long begin = System.currentTimeMillis();

            counter = 0;
            PiCalc[] threads = new PiCalc[i];
            for (int j = 0; j < i; j++) {
                threads[j] = new PiCalc();
                if (j == i - 1) {
                    threads[j].trials_thread = trials - (trials / i) * (i - 1);

                } else {
                    threads[j].trials_thread = trials / i;
                }
                threads[j].start();

            }
            for (int j = 0; j < i; j++) {
                try {
                    threads[j].join();
                    counter += threads[j].counter_inside;

                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }


            }
            long end = System.currentTimeMillis();
            System.out.println("pi=" + ((double) counter / trials) * 4);
            System.out.println("Time taken for " + i + " threads: " + (end - begin) + "ms");
            System.out.println("Speedup "  + ((double)(endSingle - beginSingle) / (end - begin)) + "ms");



        }


    }
}