package com.videohosting.controller;

import com.videohosting.client.CategoryApiClient;
import com.videohosting.dto.CategoryDto;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryApiClient categoryApiClient;

    public CategoryController(CategoryApiClient categoryApiClient) {
        this.categoryApiClient = categoryApiClient;
    }

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("categories", categoryApiClient.getAll());
        return "categories";
    }

    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddForm(Model model) {
        model.addAttribute("category", new CategoryDto());
        return "category-form";
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String add(@ModelAttribute CategoryDto category) {
        categoryApiClient.create(category);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Integer id, Model model) {
        model.addAttribute("category", categoryApiClient.getById(id));
        return "category-form";
    }

    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String update(@PathVariable Integer id, @ModelAttribute CategoryDto category) {
        categoryApiClient.update(id, category);
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Integer id) {
        categoryApiClient.delete(id);
        return "redirect:/categories";
    }
}