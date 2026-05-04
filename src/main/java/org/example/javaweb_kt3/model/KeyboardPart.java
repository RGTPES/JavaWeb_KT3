package org.example.javaweb_kt3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "keyboardPart")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class KeyboardPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Ten linh kien khong duoc de trong")
    @Size(min = 5, max = 100 , message = "Ten linh kien phai tu 5 den 100 ky tu")
    @Column(name = "part_name")
    private String partname;

    @NotBlank(message = "Hang san xuat khong duoc de trong")
    @Column(name = "manufacturer")
    private String manufacturer;
    @NotNull(message = "gia khong duoc de trong")
    @Min(value = 1 , message = "Gia phai lon hon 0")
    @Column(name = "price")
    private Double price;
    @PastOrPresent(message = "Ngay san xuat khong duoc o trong tuong lai")
    @Column(name = "release_data")
    private LocalDate releaseData;
    @Column(name = "part_image")
    private String partImage;

    @Column(name ="in_stock")
    private boolean inStock;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @NotNull(message = "danh muc khong duoc de trong")
    private ComponentCategory category;
}
