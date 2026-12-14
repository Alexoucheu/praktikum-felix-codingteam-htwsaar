import java.util.Scanner;

public class TextInterfaceHelper {

  private Scanner scanner = new Scanner(System.in);

  public double promptUserTemperature() {
    System.out.print("Bitte geben Sie die Temperatur ein: ");

    // double temperature = scanner.nextDouble(); // Heads up! Does *not* consume the newline character.

    String line = scanner.nextLine(); // Reads the entire line *including* the newline character.
    // In contrast to Scanner.nextDouble() which respects the locale, Double.parseDouble() always
    // expects the dot character as the decimal separator.
    double temperature = Double.parseDouble(line.replace(',', '.').trim());

    // OneCompiler does not print user input to the console (text box 'Output').
    // Explicitly echo user input to make the printed output easier to follow.
    System.out.println("<" + temperature + ">");

    return temperature;
  }

  public int promptUserChoice(String prompt) {
    System.out.print(prompt + ": ");

    // int choice = scanner.nextInt(); // Heads up! Does *not* consume the newline character.

    String line = scanner.nextLine(); // Reads the entire line *including* the newline character.
    int choice = Integer.parseInt(line.trim());

    // See above.
    System.out.println("<" + choice + ">");

    return choice;
  }

  public void quit() {
    scanner.close();
  }
}

