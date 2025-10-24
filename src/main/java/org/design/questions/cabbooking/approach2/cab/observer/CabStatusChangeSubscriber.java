package org.design.questions.cabbooking.approach2.cab.observer;

public interface CabStatusChangeSubscriber {
    void onEvent(CabStatusChangeEvent event);
}
