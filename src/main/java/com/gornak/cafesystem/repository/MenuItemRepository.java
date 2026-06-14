package com.gornak.cafesystem.repository;

import com.gornak.cafesystem.entity.MenuItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByCategoryId(Long categoryId);
    List<MenuItem> findByAvailable(boolean available);
    List<MenuItem> findByCategoryIdAndAvailable(Long categoryId, boolean available);

    Page<MenuItem> findAll(Pageable pageable);
    Page<MenuItem> findByCategoryId(Long categoryId, Pageable pageable);
    Page<MenuItem> findByAvailable(boolean available, Pageable pageable);
    Page<MenuItem> findByCategoryIdAndAvailable(Long categoryId, boolean available, Pageable pageable);
}
