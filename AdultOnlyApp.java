import java.util.Scanner;

public class AdultOnlyApp {
  public static void main(String[] args) {

    // ADULTS ONLY APP

    Scanner scanner = new Scanner(System.in);

    boolean isRunning = true;
    while(isRunning){
      System.out.print("How old are you? : ");
      int age = scanner.nextInt();
      System.out.println();

      if(age >= 18){
        System.out.println("You are an adult");           // CHECKS TO SEE IF USER IS ABOVE OR BELOW 18
        break;
      }
      else{
        System.out.println("You are a child");
      }
    }
  }
}
