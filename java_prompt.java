import java.util.Scanner;

public class java_prompt {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String x;
        
        x = sc.nextLine();

        System.out.println("É isso o que vocêr está quenrendo dizer ? " + x);

        sc.close();
    }
}
