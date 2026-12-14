public class TestDrive {
    public static void main(String[] args){
	CelsiusToFahrenheitStrategy cTFS = new CelsiusToFahrenheitStrategy();
    	FahrenheitToCelsiusStrategy fTCS = new FahrenheitToCelsiusStrategy();
	KilometerToMileStrategy kTMS = new KilometerToMileStrategy();
	MileToKilometerStrategy mTKS = new MileToKilometerStrategy();

	// Celsuis to Fahrenheit tests
	test(32.0, cTFS.convert(0));
	test(-40.0, cTFS.convert(-40));
	// Fahrenheit to Celsius tests
	test(0, fTCS.convert(32));
	test(100, fTCS.convert(212));
	// Kilometer to Mile tests
	test(1, kTMS.convert(1.609344));
	test(0, kTMS.convert(0));
 	// Kilometer to Mile tests
	test(1.609344, mTKS.convert(1));
	test(0, mTKS.convert(0));

	TextInterface textInterface = new TextInterface();
	textInterface.showMainMenu();   
    }
    public static void test(double expected, double actual) {
	if (Math.abs(expected - actual) <= 0.000001d) {
	    System.out.println("OK Expected: " + expected + " - actual " + actual + "\n"); 
	} else {
	    System.out.println("<> Expected: " + expected + " - Actual: " + actual + "\n");
	}
    }
}
