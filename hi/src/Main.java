import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student studentDaniyar= new Student();
        studentDaniyar.name="Daniyar";
        studentDaniyar.age=18;
        studentDaniyar.group="SE-2667";

        System.out.println(studentDaniyar.name);
        System.out.println(studentDaniyar.age);
        System.out.println(studentDaniyar.group);

        Student studentErqanat = new Student(name="Erqanat", age=34, group="SE=2667"){}
        System.out.println(studentErqanat.name);

    }
}
