package multithreadding.threadclass.task3;

public class Table {

    public synchronized void pirntTable(int no) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(no + " * " + i + " = " + (no*i) + "-----" + Thread.currentThread().getName());

            try {
                Thread.sleep(1000);
            }catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
// synchrinized is used to execute multiple threads line by line one after another