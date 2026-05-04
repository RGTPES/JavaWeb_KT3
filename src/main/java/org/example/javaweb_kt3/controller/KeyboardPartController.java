package org.example.javaweb_kt3.controller;

import lombok.RequiredArgsConstructor;
import org.example.javaweb_kt3.model.ComponentCategory;
import org.example.javaweb_kt3.model.KeyboardPart;
import org.example.javaweb_kt3.repository.ComponentCategoryRepository;
import org.example.javaweb_kt3.repository.KeyboardPartRepository;
import org.example.javaweb_kt3.service.IKeyboardPartService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
    public String List(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            Model model
    ){
        Pageable pageable = PageRequest.of(page, 5);
        Page<KeyboardPart> parts = keyboardPartService.getAll(pageable,keyword,categoryId);
        model.addAttribute("parts",parts);
        model.addAttribute("currentPage",page);
        model.addAttribute("totalPage",parts.getTotalPages());
        model.addAttribute("keyword",keyword);
        model.addAttribute("categoryId",categoryId);
        model.addAttribute("categories",componentCategoryRepository.findAll());
        return "parts/list";
    }
    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("part",new KeyboardPart());
        model.addAttribute("categories",componentCategoryRepository.findAll());
        return "parts/form";
    }
    @PostMapping("/save")
    public String save(@ModelAttribute KeyboardPart part,
                       BindingResult result,
                       Model model){
       if(result.hasErrors()){
           model.addAttribute("categories",componentCategoryRepository.findAll());
           return "parts/form";
       }
        keyboardPartService.save(part);
       return "redirect:/parts";
    }
}
