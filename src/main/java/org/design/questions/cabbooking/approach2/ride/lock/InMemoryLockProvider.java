package org.design.questions.cabbooking.approach2.ride.lock;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class InMemoryLockProvider implements LockProvider {
    private final Map<String, ReentrantLock> lockMap = new HashMap<>();

    @Override
    public boolean acquireLock(String resourceId) {
        return lockMap.computeIfAbsent(resourceId, _ -> new ReentrantLock())
                .tryLock();
    }

    @Override
    public void releaseLock(String resourceId) {
        ReentrantLock lock = lockMap.get(resourceId);
        if (lock != null && lock.isHeldByCurrentThread()) {
            lock.unlock();
        }
    }
}
