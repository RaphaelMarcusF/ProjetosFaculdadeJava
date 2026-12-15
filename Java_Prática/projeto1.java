import java.util.Scanner;

public class projeto1 {
    public static void main(String[] args) {
    Scanner leia = new Scanner(System.in);

    System.out.println("What's your name? ");
    String name = leia.nextLine();

    System.out.println("What's your state? ");
    String state = leia.nextLine();

    System.out.println("What's your gender? (M/F) ");
    char gender = leia.nextLine().charAt(0);

    System.out.println("How old are you? ");
    int age = leia.nextInt();

    System.out.println("Are you an organ donor (true/false)? ");
    boolean organDonor = leia.nextBoolean();

    System.out.println("His name is " + name);
    System.out.println("His state is " + state);
    System.out.println("His gender is " + gender);
    System.out.println("His age is " + age);
    System.out.println("His are " + organDonor);
    leia.close();
    }
}
