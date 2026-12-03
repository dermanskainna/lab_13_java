package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final List<MailInfo> queue = new ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        if (templates == null || sender == null) {
            throw new IllegalArgumentException("templates and sender must not be null");
        }
        this.templates = templates;
        this.sender = sender;
    }

    public void addMailInfo(MailInfo info) {
        if (info == null) {
            throw new IllegalArgumentException("mail info must not be null");
        }
        queue.add(info);
    }

    public int size() {
        return queue.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        int sent = 0;
        for (MailInfo info : queue) {
            sender.send(templates.create(info));
            sent++;
        }
        queue.clear();
        return sent;
    }
}
