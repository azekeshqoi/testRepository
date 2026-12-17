public class Student {
    String name;
    int age;
    String group;
    public Student(String name, int age, String group){
        this.name=name;
        this.age=age;
        this.group=group;
    }
    public Student(String name, int age){
        this.name=name;
        this.age=age;
        this.group="SE-2604";
    }
    public void toStudy(){
        System.out.println("Student "+name+" is studying at"+group);
    }
}
