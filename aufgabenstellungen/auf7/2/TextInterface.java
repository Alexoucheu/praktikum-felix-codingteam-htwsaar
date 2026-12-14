public class TextInterface {

  private FahrenheitToCelsiusStrategy fTCS = new FahrenheitToCelsiusStrategy();
  private CelsiusToFahrenheitStrategy cTFS = new CelsiusToFahrenheitStrategy();

  private TextInterfaceHelper helper = new TextInterfaceHelper();

  public void showMainMenu() {
    boolean running = true;

    while (running) {
      System.out.println("===== Hauptmenü =====");
      System.out.println("1) Umrechnung");
      System.out.println("2) Beenden");

      int choice = helper.promptUserChoice("Bitte geben Sie entweder 1 oder 2 ein");

      // See: Branching with Switch Expressions
      // https://dev.java/learn/language/constructs/basics/switch-expression/
      switch (choice) {
        case 1 -> showConverter();

        case 2 -> {
          helper.quit();
          running = false;
        }

        default -> System.out.println("Ungültige Eingabe!");
      }
    }
  }

  public void showConverter() {
    System.out.println("===== Umrechner =====");

    double temperature = helper.promptUserTemperature();

    double fahrenheit = cTFS.convert(temperature);
    double celsius = fTCS.convert(temperature);

    System.out.println(temperature + " Grad Celsius in Fahrenheit: " + fahrenheit);
    System.out.println(temperature + " Grad Fahrenheit in Celsius: " + celsius);
  }
}

