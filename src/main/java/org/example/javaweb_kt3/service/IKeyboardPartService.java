package org.example.javaweb_kt3.service;

import org.example.javaweb_kt3.model.KeyboardPart;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IKeyboardPartService {
    Page<KeyboardPart> getAll(Pageable pageable , String keyword , Long categoryId);
    KeyboardPart save(KeyboardPart part);
    KeyboardPart findById(Long id);
    void delete(Long id);

}
