import java.util.Scanner;
public static void main(String[] args) {
    System.out.println("Welcome to the CrunchTime Final Program!");
    Scanner scan = new Scanner(System.in);
    System.out.println("Please enter how much time you want to dedicate to studying (in hours).");
    double studyHours = scan.nextDouble();
    System.out.println("Please enter a class name, how important the final is (1-5), and how prepared you think you are (1-5).");
    String className = scan.next();
    int finalImportance = scan.nextInt();
    int preparedness = scan.nextInt();

}