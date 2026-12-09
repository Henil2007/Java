package record;

public class TestApp1 {
    public static void main(String[] args) {
        Student s1 = new Student(1,"Henil",12,100);

        System.out.println(s1.rno() + " " + s1.name() + " " + s1.std() + " " + s1.marks());

        System.out.println(s1);
    }
}
