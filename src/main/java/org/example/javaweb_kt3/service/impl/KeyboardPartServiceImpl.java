package org.example.javaweb_kt3.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.javaweb_kt3.model.KeyboardPart;
import org.example.javaweb_kt3.repository.KeyboardPartRepository;
import org.example.javaweb_kt3.service.IKeyboardPartService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KeyboardPartServiceImpl implements IKeyboardPartService {

    private final KeyboardPartRepository keyboardPartRepository;

    @Override
    public Page<KeyboardPart> getAll(Pageable pageable, String keyword, Long categoryId) {
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        boolean hasCategory = categoryId != null;

        if (hasKeyword && hasCategory) {
            return keyboardPartRepository.findByPartNameContainingIgnoreCaseAndCategoryId(
                    keyword.trim(), categoryId, pageable
            );
        }

        if (hasKeyword) {
            return keyboardPartRepository.findByPartNameContainingIgnoreCase(keyword.trim(), pageable);
        }

        if (hasCategory) {
            return keyboardPartRepository.findByCategoryId(categoryId, pageable);
        }

        return keyboardPartRepository.findAll(pageable);
    }

    @Override
    public KeyboardPart save(KeyboardPart part) {
        return keyboardPartRepository.save(part);
    }

    @Override
    public KeyboardPart findById(Long id) {
        return keyboardPartRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        keyboardPartRepository.deleteById(id);
    }
}