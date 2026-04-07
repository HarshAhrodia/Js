public class live {
    public static void main(String[] args) {
        PrintNumbers task = new PrintNumbers();
        Thread thread = new Thread(task);
        thread.start();
    }
}

class PrintNumbers implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}
