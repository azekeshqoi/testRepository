import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student studentDaniyar = new Student();
        studentDaniyar.name = "Daniyar";
        studentDaniyar.age = 18;
        studentDaniyar.group = "SE-2667";

        System.out.println(studentDaniyar.name);
        System.out.println(studentDaniyar.age);
        System.out.println(studentDaniyar.group);
        studentDaniyar.toStudy();

        Student studentErqanat = new Student("Erqanat", 34);
        System.out.println(studentErqanat.name);
        System.out.println(studentErqanat.age);
        System.out.println(studentErqanat.group);
    }
}

