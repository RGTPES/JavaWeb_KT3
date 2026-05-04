package org.example.javaweb_kt3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javaweb_kt3.model.ComponentCategory;
import org.example.javaweb_kt3.service.IComponentCategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/categories")
public class ComponentCategoryController {

    private final IComponentCategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "categories/list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("category", new ComponentCategory());
        return "categories/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.findById(id));
        return "categories/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("category") ComponentCategory category,
                       BindingResult result) {
        if (result.hasErrors()) {
            return "categories/form";
        }

        categoryService.save(category);
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        categoryService.delete(id);
        return "redirect:/categories";
    }
}