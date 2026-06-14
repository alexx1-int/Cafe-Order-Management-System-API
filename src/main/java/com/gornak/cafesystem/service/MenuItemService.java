package com.gornak.cafesystem.service;

import com.gornak.cafesystem.dto.request.MenuItemRequest;
import com.gornak.cafesystem.dto.response.MenuItemResponse;
import com.gornak.cafesystem.dto.response.PageResponse;
import com.gornak.cafesystem.entity.Category;
import com.gornak.cafesystem.entity.MenuItem;
import com.gornak.cafesystem.exception.ResourceNotFoundException;
import com.gornak.cafesystem.mapper.MenuItemMapper;
import com.gornak.cafesystem.repository.CategoryRepository;
import com.gornak.cafesystem.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final CategoryRepository categoryRepository;
    private final MenuItemMapper menuItemMapper;

    public List<MenuItemResponse> getAll(Boolean available, Long categoryId) {
        List<MenuItem> items;
        if (categoryId != null && available != null) {
            items = menuItemRepository.findByCategoryIdAndAvailable(categoryId, available);
        } else if (categoryId != null) {
            items = menuItemRepository.findByCategoryId(categoryId);
        } else if (available != null) {
            items = menuItemRepository.findByAvailable(available);
        } else {
            items = menuItemRepository.findAll();
        }
        return menuItemMapper.toResponseList(items);
    }

    public PageResponse<MenuItemResponse> getAll(Boolean available, Long categoryId, Pageable pageable) {
        var page = categoryId != null && available != null
                ? menuItemRepository.findByCategoryIdAndAvailable(categoryId, available, pageable)
                : categoryId != null
                ? menuItemRepository.findByCategoryId(categoryId, pageable)
                : available != null
                ? menuItemRepository.findByAvailable(available, pageable)
                : menuItemRepository.findAll(pageable);
        return PageResponse.of(page, menuItemMapper::toResponse);
    }

    public MenuItemResponse getById(Long id) {
        MenuItem item = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
        return menuItemMapper.toResponse(item);
    }

    public List<MenuItemResponse> getByCategory(Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new ResourceNotFoundException("Category not found with id: " + categoryId);
        }
        return menuItemMapper.toResponseList(menuItemRepository.findByCategoryId(categoryId));
    }

    public MenuItemResponse create(MenuItemRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.getCategoryId()));
        MenuItem item = menuItemMapper.toEntity(request);
        item.setCategory(category);
        return menuItemMapper.toResponse(menuItemRepository.save(item));
    }

    public MenuItemResponse update(Long id, MenuItemRequest request) {
        MenuItem item = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.getCategoryId()));
        item.setName(request.getName());
        item.setDescription(request.getDescription());
        item.setPrice(request.getPrice());
        item.setAvailable(request.isAvailable());
        item.setCategory(category);
        return menuItemMapper.toResponse(menuItemRepository.save(item));
    }

    public void delete(Long id) {
        if (!menuItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Menu item not found with id: " + id);
        }
        menuItemRepository.deleteById(id);
    }
}
