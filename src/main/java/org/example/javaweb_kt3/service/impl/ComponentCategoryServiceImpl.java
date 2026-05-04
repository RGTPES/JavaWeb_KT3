package org.example.javaweb_kt3.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.javaweb_kt3.model.ComponentCategory;
import org.example.javaweb_kt3.repository.ComponentCategoryRepository;
import org.example.javaweb_kt3.repository.KeyboardPartRepository;
import org.example.javaweb_kt3.service.IComponentCategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComponentCategoryServiceImpl implements IComponentCategoryService {

    private final ComponentCategoryRepository categoryRepository;
    private final KeyboardPartRepository keyboardPartRepository;

    @Override
    public List<ComponentCategory> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public ComponentCategory findById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public ComponentCategory save(ComponentCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        keyboardPartRepository.deleteByCategoryId(id);
        categoryRepository.deleteById(id);
    }
}