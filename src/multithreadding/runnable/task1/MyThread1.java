package multithreadding.runnable.task1;

public class MyThread1 implements Runnable {

    @Override
    public void run() {
        System.out.println("Hello I am thread My name is : " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();

        Thread thread1 = new Thread(t1);

        thread1.start();
    }
}
