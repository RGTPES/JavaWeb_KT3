package org.example.javaweb_kt3.service;

import org.example.javaweb_kt3.model.ComponentCategory;

import java.util.List;

public interface IComponentCategoryService {

    List<ComponentCategory> findAll();

    ComponentCategory findById(Long id);

    ComponentCategory save(ComponentCategory category);

    void delete(Long id);
}