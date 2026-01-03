package com.example.Search_API.service;

import com.example.Search_API.model.Category;
import com.example.Search_API.model.Item;
import com.example.Search_API.repository.ItemRepository;
import com.example.Search_API.specification.ItemSpecification;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class ItemServiceImpl {

    private final ItemRepository repository;

    public Page<Item> search(
            String name,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Category category,
            Pageable pageable
    ) {
        Specification<Item> spec = Specification
                .where(ItemSpecification.nameContains(name))
                .and(ItemSpecification.minPrice(minPrice))
                .and(ItemSpecification.maxPrice(maxPrice))
                .and(ItemSpecification.hasCategory(category));

        return repository.findAll(spec, pageable);
    }

}
