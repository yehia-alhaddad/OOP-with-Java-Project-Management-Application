package codes;
import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        System.out.println("hello mother fucker, give me your name bitch");
        Scanner scan = new Scanner(System.in);
        String username = scan.nextLine();
        System.out.println("bitch, your name is " + username);

        Exit myExit = new Exit();
        myExit.setname("john");
        System.out.println(myExit.getName());
    }
}