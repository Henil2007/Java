package multithreadding.threadclass.task4;

public class MyThread1 extends Thread{
    @Override
    public void run() {
        if (Thread.currentThread().isDaemon()) {
            System.out.println("MyThread -- I am Daemon thread");
        }
        else {
            for (int i = 1; i < 4; i++) {
                try {
                    Thread.sleep(700);

                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println(Thread.currentThread().getName() + "---" + i);
            }
        }
    }

    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        MyThread1 t2 = new MyThread1();
        MyThread1 t3 = new MyThread1();

        t1.setDaemon(true);

        t1.start();
        t2.start();
        t3.start();
    }
}