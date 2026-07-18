import java.util.Scanner;
import javax.swing.JOptionPane;

public class java_VSCode {

    public static void main(String[]args ) throws Exception {

        Scanner sc = new Scanner(System.in);

        String x = sc.nextLine();

        JOptionPane.showMessageDialog(null, x);
        
        sc.close();
    }
}