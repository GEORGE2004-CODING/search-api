package com.example.Search_API.controller;

import com.example.Search_API.model.Category;
import com.example.Search_API.model.Item;
import com.example.Search_API.service.ItemServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/items")
@AllArgsConstructor
public class ItemsController {

    private final ItemServiceImpl itemService;

    @GetMapping("/items")
    public Page<Item> searchItems(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Category category,
            Pageable pageable
    ) {
        return itemService.search(name, minPrice, maxPrice, category, pageable);
    }


}
