public class Student {
    //fields
    private String name;
    private int age;
    private final String group;
    public static int count = 0;
    //constructors

    public Student(){
        this.name=name;
        this.age=age;
        this.group="SE-2667";
        count++;
    }
    public Student(String name, int age){
        this.name=name;
        this.age=age;
        this.group="SE-0000";
        count++;
    }
    //methods
    public void toStudy(){
        System.out.println("Student "+name+" is studying at "+group);
    }
    public static void totestwithoutobject(){
        System.out.println("tested");
    }

    //setters and getters
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return this.age;
    }
    public static void setCount(){
        Student.count=count;
    }
    public static int getcount(){
        return count;
    }

}
