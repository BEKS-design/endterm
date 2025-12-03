package com.example.demo.repository.custom;

import com.example.demo.entity.Item;
import java.util.List;

public interface ItemCriteriaRepository {
    List<Item> findByNameContains(String part);
}
