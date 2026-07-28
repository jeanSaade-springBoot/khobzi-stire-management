package com.khobzi.repository;

import com.khobzi.domain.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
    java.util.List<Item> findByActiveTrueOrderByNameAsc();
}
