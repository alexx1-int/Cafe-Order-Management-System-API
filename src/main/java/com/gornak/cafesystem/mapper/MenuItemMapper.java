package com.gornak.cafesystem.mapper;

import com.gornak.cafesystem.dto.request.MenuItemRequest;
import com.gornak.cafesystem.dto.response.MenuItemResponse;
import com.gornak.cafesystem.entity.MenuItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MenuItemMapper {

    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    MenuItemResponse toResponse(MenuItem menuItem);

    List<MenuItemResponse> toResponseList(List<MenuItem> menuItems);

    @Mapping(target = "category", ignore = true)
    @Mapping(target = "id", ignore = true)
    MenuItem toEntity(MenuItemRequest request);
}
