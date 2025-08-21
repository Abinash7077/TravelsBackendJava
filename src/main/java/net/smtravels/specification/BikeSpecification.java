package net.smtravels.specification;

import net.smtravels.dto.Requests.TravelFilterRequest;
import net.smtravels.models.Bike;
import org.springframework.data.jpa.domain.Specification;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class BikeSpecification {

    public static Specification<Bike> filterBy(TravelFilterRequest filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getMinPrice() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), filter.getMinPrice()));
            }
            if (filter.getMaxPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), filter.getMaxPrice()));
            }

            if ("price".equalsIgnoreCase(filter.getSortBy())) {
                query.orderBy("DESC".equalsIgnoreCase(filter.getSortOrder())
                        ? cb.desc(root.get("price"))
                        : cb.asc(root.get("price")));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
