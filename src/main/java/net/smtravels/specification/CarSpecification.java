package net.smtravels.specification;

import net.smtravels.dto.Requests.TravelFilterRequest;
import net.smtravels.models.Car;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.criteria.Predicate;

public class CarSpecification {
    public static Specification<Car> filterBy(TravelFilterRequest filter){
        return(root,query,cb)->{
            List<Predicate> predicates = new ArrayList<>();
            if(filter.getLocation() !=null){
                //
            }
            if(filter.getMinPrice() !=null){
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"),filter.getMinPrice()));
            }
            if(filter.getMaxPrice() !=null){
                predicates.add(cb.lessThanOrEqualTo(root.get("price"),filter.getMaxPrice()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
