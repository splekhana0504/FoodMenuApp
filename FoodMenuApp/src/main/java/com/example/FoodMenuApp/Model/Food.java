package com.example.FoodMenuApp.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="food")
//@Getter
//@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
//@ToString-> when ur using @data
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String category;
    private Double price;
    @Column(length=500)
    private String description;
    private Double rating;
    private Boolean available;
    private String imageUrl;
    private Boolean special;

}
