package org.design.questions.cabbooking.approach2.cab.observer;

public interface CabStatusChangePublisher {
    void addSubscriber(CabStatusChangeSubscriber subscriber);
    void removeSubscriber(CabStatusChangeSubscriber subscriber);
    void publish(CabStatusChangeEvent event);
}
