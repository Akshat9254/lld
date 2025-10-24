package org.design.questions.cabbooking.approach1.cab;

public class CabService {
    private final CabRepository cabRepository;

    public CabService(CabRepository cabRepository) {
        this.cabRepository = cabRepository;
    }

    public void saveCab(Cab cab) {
        cabRepository.save(cab);
    }
}
