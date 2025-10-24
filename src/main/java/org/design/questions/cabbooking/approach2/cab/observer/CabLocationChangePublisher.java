package org.design.questions.cabbooking.approach2.cab.observer;

public interface CabLocationChangePublisher {
    void addSubscriber(CabLocationChangeSubscriber subscriber);
    void removeSubscriber(CabLocationChangeSubscriber subscriber);
    void publish(CabLocationChangeEvent event);
}
