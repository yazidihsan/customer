package util;

public final class InputValueValidation {

    private InputValueValidation() {
        throw new AssertionError("Utility class tidak boleh diinstansiasi.");
    }

    public static void requireNonBlank( String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " tidak boleh kosong.");
        }
    }

    public static double requireNonNegative(double value, String fieldName) {
        if (Double.isNaN(value) || Double.isInfinite(value) || value < 0) {
            throw new IllegalArgumentException(fieldName + " tidak boleh negatif atau tidak valid.");
        }
        return value;
    }

    public static double requirePercentage(double value, String fieldName) {
        if (Double.isNaN(value) || Double.isInfinite(value) || value < 0 || value > 100) {
            throw new IllegalArgumentException(fieldName + " harus di antara 0 sampai 100.");
        }
        return value;
    }
}