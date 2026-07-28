package com.khobzi.repository;

import com.khobzi.domain.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    java.util.List<Supplier> findByActiveTrueOrderByNameAsc();
}
