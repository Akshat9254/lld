package org.design.questions.foodordering.approach1.notification;

import org.design.questions.foodordering.approach1.order.OrderStatusUpdateConsumer;
import org.design.questions.foodordering.approach1.order.OrderStatusUpdateEvent;

public class NotificationService implements OrderStatusUpdateConsumer {
    private static final String TEMPLATE = "Status updated %s -> %s for orderId: %s";
    private NotificationSender notificationSender;

    public void setNotificationSender(NotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }

    @Override
    public void onEvent(OrderStatusUpdateEvent event) {
        notificationSender.sendNotification(String.format(TEMPLATE, event.oldStatus(), event.newStatus(), event.order().getId()));
    }
}
