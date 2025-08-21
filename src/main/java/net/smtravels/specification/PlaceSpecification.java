package net.smtravels.specification;

import net.smtravels.dto.Requests.TravelFilterRequest;
import net.smtravels.models.Place;
import org.springframework.data.jpa.domain.Specification;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class PlaceSpecification {

    public static Specification<Place> filterBy(TravelFilterRequest filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getLocation() != null && !filter.getLocation().trim().isEmpty()) {
                predicates.add(cb.equal(cb.lower(root.get("location")), filter.getLocation().trim().toLowerCase()));
            }
            if (filter.getMinPrice() != null) {
                // Places may not have price. If they do, adapt to field name.
            }
            if ("rating".equalsIgnoreCase(filter.getSortBy())) {
                query.orderBy("DESC".equalsIgnoreCase(filter.getSortOrder())
                        ? cb.desc(root.get("rating"))
                        : cb.asc(root.get("rating")));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
