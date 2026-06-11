public class Example12_1 {
    public static void main(String args[]) {

        SpeakElephant elephant = new SpeakElephant();
        SpeakCar car = new SpeakCar();

        Thread speakElephant = new Thread(elephant, "大象");
        Thread speakCar = new Thread(car, "车");

        speakElephant.start();
        speakCar.start();

        for (int i = 1; i <= 15; i++) {
            System.out.print("主人" + i + " ");
        }
    }
}

class SpeakElephant implements Runnable {
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        for (int i = 1; i <= 20; i++) {
            System.out.print(threadName + i + " ");
        }
    }
}

class SpeakCar implements Runnable {
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        for (int i = 1; i <= 20; i++) {
            System.out.print(threadName + i + " ");
        }
    }
}
