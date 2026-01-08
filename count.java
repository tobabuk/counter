import java.util.Scanner;

public class count {

    static class countUp implements Runnable {

        @Override
        public void run() {
            for (int i = 0; i <= 20; i++) {
                System.out.println(i + "\n");

            }
        }
    }

        static class countDown implements Runnable{


            @Override
            public void run() {
                for (int i = 20; i >= 0; i--) {
                    System.out.println(i + "\n");

                }
            }
        }


    public static void main(String[] args) {
        Thread t1 = new Thread(new countUp());
        t1.start();
        Thread t2 = new Thread(new countDown());
        t2.start();

    }
}


