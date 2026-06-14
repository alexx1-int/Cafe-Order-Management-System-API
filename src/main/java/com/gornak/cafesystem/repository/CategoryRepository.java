package com.gornak.cafesystem.repository;

import com.gornak.cafesystem.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
