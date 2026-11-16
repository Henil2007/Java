package multithreadding.threadclass.task1;

public class MyThread2 extends Thread {

    @Override
    public void run() {
//        System.out.println("Hello I am Thread . My name is : " + Thread.currentThread().getName());
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + "---" + Thread.currentThread().getName());

            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }

    public static void main(String[] args) {

        MyThread2 t1 = new MyThread2();
        MyThread2 t2 = new MyThread2();
        MyThread2 t3 = new MyThread2();

        t1.start();
        t2.start();
        t3.start();

    }
}
