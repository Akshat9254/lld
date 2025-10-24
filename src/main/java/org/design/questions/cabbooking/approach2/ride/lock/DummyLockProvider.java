package org.design.questions.cabbooking.approach2.ride.lock;

public class DummyLockProvider implements LockProvider {
    @Override
    public boolean acquireLock(String resourceId) {
        return true;
    }

    @Override
    public void releaseLock(String resourceId) {

    }
}
