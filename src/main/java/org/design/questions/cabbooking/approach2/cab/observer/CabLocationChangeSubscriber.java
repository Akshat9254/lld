package org.design.questions.cabbooking.approach2.cab.observer;

public interface CabLocationChangeSubscriber {
    void onEvent(CabLocationChangeEvent event);
}
