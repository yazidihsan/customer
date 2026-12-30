package util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public final class MoneyFormatter {
    private static final DecimalFormat FORMATTER;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.forLanguageTag("id-ID"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        FORMATTER = new DecimalFormat("#,##0.##", symbols);
    }

    private MoneyFormatter() {
    }

    public static String format(double amount) {
        return FORMATTER.format(amount);
    }
}