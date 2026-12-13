package ua.edu.ucu.apps.orders.mail;

public class GiftMail implements MailTemplate {
    private static final int ADULT_AGE = 18;

    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < ADULT_AGE ? "a box of chocolates" : "a bottle of wine";
        String body = MailTemplate.greeting(client)
                + "\n\nThank you for shopping with us. Your next order comes with " + gift + ".";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
