public class TestSleep_1 {
    public static void main(String[] args) {
        TicketThread t1 = new TicketThread("张三");
        TicketThread t2 = new TicketThread("李四");
        TicketThread t3 = new TicketThread("王五");
        t1.start();
        t2.start();
        t3.start();
    }
}

class TicketThread extends Thread {
    private static int ticketNums = 10;

    public TicketThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        while (true) {
            synchronized (TicketThread.class) {
                if (ticketNums > 0) {
                    System.out.println(Thread.currentThread().getName() + "买了第" + ticketNums-- + "票");
                } else {
                    break;
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}