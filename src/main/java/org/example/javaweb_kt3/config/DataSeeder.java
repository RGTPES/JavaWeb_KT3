package org.example.javaweb_kt3.config;

import lombok.RequiredArgsConstructor;
import org.example.javaweb_kt3.model.ComponentCategory;
import org.example.javaweb_kt3.model.KeyboardPart;
import org.example.javaweb_kt3.repository.ComponentCategoryRepository;
import org.example.javaweb_kt3.repository.KeyboardPartRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ComponentCategoryRepository categoryRepository;
    private final KeyboardPartRepository keyboardPartRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0 || keyboardPartRepository.count() > 0) {
            return;
        }

        ComponentCategory switchCate = createCategory("Switch", "Cong tac ban phim co");
        ComponentCategory keycapCate = createCategory("Keycap", "Nut phim thay the");
        ComponentCategory caseCate = createCategory("Case", "Vo ban phim");

        createPart("Blue Switch", "Outemu", 55000.0, LocalDate.of(2023, 1, 15), "", true, switchCate);
        createPart("Red Switch", "Gateron", 70000.0, LocalDate.of(2023, 3, 10), "", true, switchCate);
        createPart("Brown Switch", "Akko", 85000.0, LocalDate.of(2022, 8, 20), "", false, switchCate);
        createPart("Silent Switch", "Kailh", 95000.0, LocalDate.of(2024, 2, 5), "", true, switchCate);

        createPart("Keycap Trang Den", "OEM", 250000.0, LocalDate.of(2022, 5, 12), "", true, keycapCate);
        createPart("Keycap Xanh Trang", "Akko", 390000.0, LocalDate.of(2023, 7, 25), "", true, keycapCate);
        createPart("Keycap PBT Pastel", "YMDK", 450000.0, LocalDate.of(2024, 4, 18), "", false, keycapCate);
        createPart("Keycap Retro", "XDA", 320000.0, LocalDate.of(2021, 11, 9), "", true, keycapCate);

        createPart("Case Nhua 60%", "Tester68", 300000.0, LocalDate.of(2022, 6, 1), "", true, caseCate);
        createPart("Case Nhom 65%", "Monsgeek", 1200000.0, LocalDate.of(2023, 10, 5), "", true, caseCate);
        createPart("Case Trong Suot", "KBDiy", 650000.0, LocalDate.of(2024, 1, 22), "", false, caseCate);
        createPart("Case Den 75%", "Leobog", 850000.0, LocalDate.of(2023, 12, 12), "", true, caseCate);
    }

    private ComponentCategory createCategory(String name, String description) {
        ComponentCategory category = new ComponentCategory();
        category.setName(name);
        category.setDescription(description);
        return categoryRepository.save(category);
    }

    private void createPart(String partName,
                            String manufacturer,
                            Double price,
                            LocalDate releaseDate,
                            String partImage,
                            Boolean inStock,
                            ComponentCategory category) {
        KeyboardPart part = new KeyboardPart();
        part.setPartName(partName);
        part.setManufacturer(manufacturer);
        part.setPrice(price);
        part.setReleaseDate(releaseDate);
        part.setPartImage(partImage);
        part.setInStock(inStock);
        part.setCategory(category);

        keyboardPartRepository.save(part);
    }
}