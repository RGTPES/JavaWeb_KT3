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
public class KeyboardPartSereviceImpl implements IKeyboardPartService {
    private final KeyboardPartRepository repository;

    @Override
    public Page<KeyboardPart> getAll(Pageable pageable, String keyword, Long categoryId) {
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        boolean hasCategory = categoryId != null;
        if(hasKeyword && hasCategory){
            return repository.findByPartnameContainingIgnoreCaseAndCategoryId(keyword,categoryId,pageable);
        }
        if(hasKeyword){
            return repository.findByPartNameContainingIgnoreCase(keyword,pageable);
        }
        if(hasCategory){
            return repository.findByCategoryId(categoryId,pageable);
        }
        return repository.findAll(pageable);
    }

    @Override
    public KeyboardPart save(KeyboardPart part) {
        return  repository.save(part);
    }

    @Override
    public KeyboardPart findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
     repository.deleteById(id);
    }
}
