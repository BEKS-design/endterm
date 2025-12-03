package com.example.demo.repository.custom.impl;

import com.example.demo.entity.Item;
import com.example.demo.repository.custom.ItemCriteriaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ItemCriteriaRepositoryImpl implements ItemCriteriaRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Item> findByNameContains(String part) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Item> query = cb.createQuery(Item.class);
        Root<Item> root = query.from(Item.class);

        Predicate predicate = cb.like(cb.lower(root.get("name")), "%" + part.toLowerCase() + "%");

        query.select(root).where(predicate);

        return em.createQuery(query).getResultList();
    }
}
