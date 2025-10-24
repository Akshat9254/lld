package org.design.questions.foodordering.approach1.notification;

public class EmailNotificationSender implements NotificationSender {
    private final String toEmail;

    public EmailNotificationSender(String toEmail) {
        this.toEmail = toEmail;
    }

    @Override
    public void sendNotification(String content) {
        System.out.println("Sending email to: " + toEmail + " with content: [" + content + "]");
    }
}
