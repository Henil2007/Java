package multithreadding.threadclass.task1;

import javax.swing.plaf.TableHeaderUI;

public class MyThread3 extends Thread {

    @Override
    public void run() {

        for (int i = 1; i <= 3; i++) {
            System.out.println(i + "---" + Thread.currentThread().getName());

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }

    public static void main(String[] args) {

        MyThread3 t1 = new MyThread3();
        MyThread3 t2 = new MyThread3();
        MyThread3 t3 = new MyThread3();

        t1.setName("C");
        t2.setName("C++");
        t3.setName("Java");

        t1.setPriority(Thread.MAX_PRIORITY); //10
        t2.setPriority(Thread.MIN_PRIORITY); // 1
        t3.setPriority(Thread.NORM_PRIORITY); // 5

        t1.start();
        t2.start();
        t3.start();

    }
}
