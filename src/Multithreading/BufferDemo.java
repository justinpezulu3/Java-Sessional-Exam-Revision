package Multithreading;

public class BufferDemo {
        public static void main(String[] args) {
            ProducerConsumerBuffer b = new ProducerConsumerBuffer();
            new Producer(b).start();
            new Consumer(b).start();
        }
    }


