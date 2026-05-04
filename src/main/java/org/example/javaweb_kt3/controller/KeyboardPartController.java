package org.example.javaweb_kt3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javaweb_kt3.model.KeyboardPart;
import org.example.javaweb_kt3.repository.ComponentCategoryRepository;
import org.example.javaweb_kt3.service.IKeyboardPartService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/parts")
public class KeyboardPartController {

    private final IKeyboardPartService keyboardPartService;
    private final ComponentCategoryRepository componentCategoryRepository;

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            Model model
    ) {
        Page<KeyboardPart> parts = keyboardPartService.getAll(
                PageRequest.of(page, 5),
                keyword,
                categoryId
        );

        model.addAttribute("parts", parts);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", parts.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("categories", componentCategoryRepository.findAll());

        return "parts/list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("part", new KeyboardPart());
        model.addAttribute("categories", componentCategoryRepository.findAll());
        return "parts/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("part", keyboardPartService.findById(id));
        model.addAttribute("categories", componentCategoryRepository.findAll());
        return "parts/form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("part") KeyboardPart part,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("categories", componentCategoryRepository.findAll());
            return "parts/form";
        }

        keyboardPartService.save(part);
        return "redirect:/parts";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        keyboardPartService.delete(id);
        return "redirect:/parts";
    }
}