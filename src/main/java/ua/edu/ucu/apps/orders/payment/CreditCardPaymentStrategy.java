package ua.edu.ucu.apps.orders.payment;

/** Accepts a 16-digit card number (spaces allowed) that passes the Luhn check; counts what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private static final int CARD_LENGTH = 16;

    private final boolean valid;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.valid = isValid(cardNumber);
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValid(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        String digits = cardNumber.replace(" ", "");
        if (digits.length() != CARD_LENGTH || !digits.chars().allMatch(Character::isDigit)) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < CARD_LENGTH; i++) {
            int digit = digits.charAt(CARD_LENGTH - 1 - i) - '0';
            if (i % 2 == 1) {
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
