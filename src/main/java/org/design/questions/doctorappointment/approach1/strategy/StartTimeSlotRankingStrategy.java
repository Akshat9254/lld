package org.design.questions.doctorappointment.approach1.strategy;

import org.design.questions.doctorappointment.approach1.entity.Slot;

import java.util.Comparator;
import java.util.List;

public class StartTimeSlotRankingStrategy implements SlotRankingStrategy {
    @Override
    public List<Slot> rankSlots(List<Slot> slots) {
        return slots.stream()
                .sorted(Comparator.comparing(Slot::from))
                .toList();
    }
}
