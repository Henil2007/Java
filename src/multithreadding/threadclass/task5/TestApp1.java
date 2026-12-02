package multithreadding.threadclass.task5;

import multithreadding.threadclass.task3.MyThread2;
import multithreadding.threadclass.task3.MyThread3;

public class TestApp1 {
    public static void main(String[] args) {
        Table resourec = new Table();

        MyThread1 t1 = new MyThread1(resourec);
        MyThread1 t2 = new MyThread1(resourec);
        MyThread1 t3 = new MyThread1(resourec);

        t1.start();
        t2.start();
        t3.start();

    }
}
