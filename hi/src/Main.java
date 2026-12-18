import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student studentErqanat = new Student("Erqanat", 34);
        System.out.println(studentErqanat.getAge());
        System.out.println(studentErqanat.getName());
        System.out.println(Student.count);
        Student studentErgulan = new Student("Ergulan", 42);
        System.out.println(Student.getcount());
        System.out.println(studentErgulan.getAge());
        System.out.println(studentErgulan.getName());
        System.out.println(Student.count);
        Student.totestwithoutobject();
    }
}

