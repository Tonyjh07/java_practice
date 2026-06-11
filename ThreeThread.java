
class ThreadA extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("ThreadA" + i);
        }
    }
}

class RunnableB implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("ThreadB" + i);
        }
    }
}

public class ThreeThread {
    public static void main(String[] args) {
        ThreadA tA = new ThreadA();
        tA.start();

        RunnableB rB = new RunnableB();
        Thread tB = new Thread(rB);
        tB.start();

        for (int i = 1; i <= 100; i++) {
            System.out.println("main" + i);
        }
    }
}