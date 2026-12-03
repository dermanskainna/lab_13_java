package ua.edu.ucu.apps.orders.mail;

/** Birthday letter template. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\nHappy birthday! Wishing you joy and blooming flowers!";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}
