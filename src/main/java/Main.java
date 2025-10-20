// import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Scanner;// import org.junit.jupiter.api.Test;

public class Main {
  public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in); 

            System.out.print("Podaj pierwszą liczbę (a): ");
            double a = scanner.nextDouble(); 

            System.out.print("Podaj drugą liczbę (b): ");
            double b = scanner.nextDouble(); 

            double suma = a + b; 

            System.out.println("Suma liczb " + a + " i " + b + " wynosi: " + suma);

            scanner.close(); 
        }
    }