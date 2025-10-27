import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Wybierz operację: ");
    System.out.println("1. Suma");
    System.out.println("2. Różnica");
    System.out.println("3. Iloczyn");
    System.out.println("4. Iloraz");
    System.out.println("Twój wybór: ");
    int wybor = scanner.nextInt();

    System.out.println("Podaj pierwszą liczbę: ");
    double a = scanner.nextDouble();

    System.out.println("Podaj drugą liczbę: ");
    double b = scanner.nextDouble();

    switch (wybor) {

      case 1:
        System.out.println("Suma: " + (a + b));
        break;

      case 2:
        System.out.println("Różnica: " + (a - b));
        break;

      case 3:
        System.out.println("Iloczyn: " + (a * b));

      case 4:
        if (b == 0)

        {
          System.out.println("Zero w mianowniku? O rety, o rany! Takie działanie         - to koniec zabawy");
        }

        else

        {
          System.out.println("Iloraz = " + (a / b));
        }
        break;
      default:

        System.out.println("Nieprawidłowa operacja! Wybierz opcję od 1 do 4! >:( ");
    }

    scanner.close();
  }
}