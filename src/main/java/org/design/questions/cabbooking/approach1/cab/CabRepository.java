package org.design.questions.cabbooking.approach1.cab;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CabRepository {

    private CabRepository() {
        cabs = new HashMap<>();
    }

    private static final class CabRepositoryHolder {
        private static final CabRepository INSTANCE = new CabRepository();
    }

    public static CabRepository getInstance() {
        return CabRepositoryHolder.INSTANCE;
    }

    private final Map<String, Cab> cabs;

    public void save(Cab cab) {
        cabs.put(cab.getId(), cab);
    }

    public Optional<Cab> findById(String id) {
        if(!cabs.containsKey(id)) return Optional.empty();
        return Optional.of(cabs.get(id));
    }
}
