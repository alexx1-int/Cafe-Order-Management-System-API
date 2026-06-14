package com.gornak.cafesystem.mapper;

import com.gornak.cafesystem.dto.request.CategoryRequest;
import com.gornak.cafesystem.dto.response.CategoryResponse;
import com.gornak.cafesystem.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {
    CategoryResponse toResponse(Category category);
    List<CategoryResponse> toResponseList(List<Category> categories);
    Category toEntity(CategoryRequest request);
}
