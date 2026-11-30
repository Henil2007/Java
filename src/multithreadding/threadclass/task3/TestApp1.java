package multithreadding.threadclass.task3;

public class TestApp1 {
    public static void main(String[] args) {
        Table resourec = new Table();

        MyThread1 t1 = new MyThread1(resourec);
        MyThread2 t2 = new MyThread2(resourec);
        MyThread3 t3 = new MyThread3(resourec);

        t1.start();
        t2.start();
        t3.start();

    }
}
