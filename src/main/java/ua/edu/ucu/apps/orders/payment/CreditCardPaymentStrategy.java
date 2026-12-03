package ua.edu.ucu.apps.orders.payment;

/** Accepts a 16-digit card number (spaces allowed) that passes the Luhn check; counts what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private final boolean valid;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.valid = isValidCardNumber(cardNumber);
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || amount <= 0 || Double.isNaN(amount)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValidCardNumber(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        String digits = cardNumber.replace(" ", "");
        if (digits.length() != 16) {
            return false;
        }
        int sum = 0;
        for (int i = digits.length() - 1; i >= 0; i--) {
            char c = digits.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
            int digit = c - '0';
            if ((digits.length() - 1 - i) % 2 == 1) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
        }
        return sum % 10 == 0;
    }
}
