import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a=scanner.nextInt();
        int[] c=new int[a];
        for(int i=0; i<c.length; i++) {
            c[i] = scanner.nextInt();
        }
        for(int i=0; i<c.length; i++) {
            if(c[i]>c[i+1]){
                c[i]=c[i+1];
            } else{
                continue;
            }
            System.out.println(c[i]);
        }

    }
}
