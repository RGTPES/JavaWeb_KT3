package org.example.javaweb_kt3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "keyboard_part")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class KeyboardPart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ten linh kien khong duoc de trong")
    @Size(min = 5, max = 100, message = "Ten linh kien phai tu 5 den 100 ky tu")
    @Column(name = "part_name")
    private String partName;

    @NotBlank(message = "Hang san xuat khong duoc de trong")
    private String manufacturer;

    @NotNull(message = "Gia khong duoc de trong")
    @Min(value = 1, message = "Gia phai lon hon 0")
    private Double price;

    @PastOrPresent(message = "Ngay san xuat khong duoc o trong tuong lai")
    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "part_image")
    private String partImage;

    @Column(name = "in_stock")
    private boolean inStock;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @NotNull(message = "Danh muc khong duoc de trong")
    private ComponentCategory category;
}