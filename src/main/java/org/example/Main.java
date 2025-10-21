package org.example;

public class Main {
    public static void main(String[] args) {

        BlockingQueue<Buyer> queue = new BlockingQueue<>(4);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    System.out.println("Producer: пытаюсь добавить покупателя " + i + ", размер очереди: " + queue.size());
                    queue.enqueue(new Buyer(i));
                    System.out.println("Producer: добавил покупателя " + i + ", размер очереди: " + queue.size());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });


        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    System.out.println("Consumer: пытаюсь взять покупателя, размер очереди: " + queue.size());
                    Buyer b = queue.dequeue();
                    System.out.println("Consumer: взял " + b + ", размер очереди: " + queue.size());

                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        try {
            Thread.sleep(1000); // задержка, чтобы очередь заполнилась (для наглядности)
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Размер очереди: " + queue.size());


    }
}