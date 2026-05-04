package org.example.javaweb_kt3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "componentcategory")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ComponentCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @OneToMany(mappedBy = "category" , cascade = CascadeType.ALL)
    private List<KeyboardPart>  keyboardParts = new ArrayList<>();
}
