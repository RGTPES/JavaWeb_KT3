package org.example.javaweb_kt3.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "component_category")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ComponentCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<KeyboardPart> keyboardParts = new ArrayList<>();
}