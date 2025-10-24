package org.design.questions.cabbooking.approach2.ride.lock;


public interface LockProvider {
    boolean acquireLock(String resourceId);
    void releaseLock(String resourceId);
}
