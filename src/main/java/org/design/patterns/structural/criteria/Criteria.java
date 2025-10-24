package org.design.patterns.structural.criteria;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@FunctionalInterface
public interface Criteria<T> {
    List<T> match(List<T> products);

    default Criteria<T> and(Criteria<T> other) {
        return items -> other.match(this.match(items));
    }

    default Criteria<T> or(Criteria<T> other) {
        return items -> {
            Set<T> result = new HashSet<>(this.match(items));
            result.addAll(other.match(items));
            return new ArrayList<>(result);
        };
    }

    static <T> Criteria<T> and(List<Criteria<T>> criteriaList) {
        return items -> {
            List<T> filtered = items;
            for(Criteria<T> criteria: criteriaList) {
                filtered = criteria.match(filtered);
            }
            return filtered;
        };
    }

    static <T> Criteria<T> or(List<Criteria<T>> criteriaList) {
        return items -> {
            Set<T> result = new HashSet<>(items);
            for(Criteria<T> criteria: criteriaList) {
                result.addAll(criteria.match(items));
            }
            return new ArrayList<>(result);
        };
    }
}
