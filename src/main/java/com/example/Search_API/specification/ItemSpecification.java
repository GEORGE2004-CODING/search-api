package com.example.Search_API.specification;

import com.example.Search_API.model.Category;
import com.example.Search_API.model.Item;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class ItemSpecification {

    public static Specification<Item> nameContains(String name){
        return ((root, query, cb) ->
                name == null ? null :
                cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
    }

    public static Specification<Item> minPrice(BigDecimal min) {
        return (root, query, cb) ->
                min == null ? null :
                        cb.greaterThanOrEqualTo(root.get("price"), min);
    }

    public static Specification<Item> maxPrice(BigDecimal max) {
        return (root, query, cb) ->
                max == null ? null :
                        cb.lessThanOrEqualTo(root.get("price"), max);
    }

    public static Specification<Item> hasCategory(Category category) {
        return (root, query, cb) ->
                category == null ? null :
                        cb.equal(root.get("category"), category);
    }
}
