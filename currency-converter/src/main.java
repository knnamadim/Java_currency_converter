package currencyConverter;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Currency> currencies = Currency.init();

        // Example: Convert 100 USD to EUR
        Currency usd = currencies.get(0); // US Dollar
        Double conversionRate = usd.getExchangeValues().get("EUR");
        Double result = Currency.convert(100.0, conversionRate);

        System.out.println("100 USD = " + result + " EUR");
    }
}
