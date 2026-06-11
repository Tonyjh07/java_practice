public class TestSleep_2 {
    public static void main(String[] args) {
        BuyTicket ticket = new BuyTicket();
        new Thread(ticket, "张三").start();
        new Thread(ticket, "李四").start();
        new Thread(ticket, "王五").start();
    }
}

class BuyTicket implements Runnable {
    private int ticketNums = 10;

    @Override
    public void run() {
        while (true) {
            if (!sellTicket()) {
                break;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private synchronized boolean sellTicket() {
        if (ticketNums > 0) {
            System.out.println(Thread.currentThread().getName() + "买了第" + ticketNums-- + "票");
            return true;
        } else {
            return false;
        }
    }
}