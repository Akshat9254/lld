package org.design.questions.doctorappointment.approach1.strategy;

import org.design.questions.doctorappointment.approach1.entity.Slot;

import java.util.List;

public interface SlotRankingStrategy {
    List<Slot> rankSlots(List<Slot> slots);
}
