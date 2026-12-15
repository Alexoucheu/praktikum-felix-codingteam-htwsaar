class KilometerToMileStrategy extends ConversionStrategy {
    @Override public double convert(double value) {
		return (value / 1.609344);
    }
}
