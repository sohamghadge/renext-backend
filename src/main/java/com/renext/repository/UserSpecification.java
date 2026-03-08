package com.renext.repository;

import com.renext.model.PrimaryClassification;
import com.renext.model.User;
import com.renext.model.UserType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public final class UserSpecification {

    private UserSpecification() {}

    public static Specification<User> filtered(UserType userType,
                                               PrimaryClassification primaryClassification,
                                               String search) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Always filter to active users only
            predicates.add(cb.isTrue(root.get("isActive")));

            if (userType != null) {
                predicates.add(cb.equal(root.get("userType"), userType));
            }

            if (primaryClassification != null) {
                predicates.add(cb.equal(root.get("primaryClassification"), primaryClassification));
            }

            if (search != null && !search.isBlank()) {
                String pattern = "%" + search.toLowerCase() + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("name")), pattern),
                        cb.like(cb.lower(root.get("email")), pattern),
                        cb.like(cb.lower(root.get("username")), pattern)
                ));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
