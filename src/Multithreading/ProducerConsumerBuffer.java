package Multithreading;

public class ProducerConsumerBuffer {
        private int data;
        private boolean available = false;

        public synchronized void put(int value) throws InterruptedException {
            while (available) wait();
            data = value;
            available = true;
            notify();
        }

        public synchronized int get() throws InterruptedException {
            while (!available) wait();
            available = false;
            notify();
            return data;
        }
    }

    class Producer extends Thread {
        private ProducerConsumerBuffer buffer;
        Producer(ProducerConsumerBuffer b) {
            buffer = b;
        }

        public void run() {
            for (int i = 1; i <= 5; i++) {
                try {
                    buffer.put(i);
                    System.out.println("Produced " + i);
                } catch (InterruptedException e) {}
            }
        }
    }

    class Consumer extends Thread {
        private ProducerConsumerBuffer buffer;
        Consumer(ProducerConsumerBuffer b) {
            buffer = b;
        }

        public void run() {
            for (int i = 1; i <= 5; i++) {
                try {
                    System.out.println("Consumed " + buffer.get());
                } catch (InterruptedException e) {}
            }
        }
    }

//BufferDemo

