package thread.Multithreading;

public class JointhreadExemple {
    public static void main(String[] args) {
        Thread t1 = new Thread(
                () ->{
                    for (int i = 0; i < 5; i++) {
                        System.out.println("Thread 1: " + i);
                    }
                }
        );
        Thread t2 = new Thread(
                () ->{
                    for (int i = 0; i < 25; i++) {
                        System.out.println("Thread 2: " + i);
                    }
                }
        );


        System.out.println("Starting t1 and t2");
        t1.start();
        t2.start();
        try {
            t2.join();


        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Done with t1 and t2");

    }
}
