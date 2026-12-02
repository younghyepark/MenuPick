package com.example.demo.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MenuDTO {
    private int id;
    private String name;
    private String category;
    private String description;
    private String allergens;

    private String type;
    private String calorieLevel;
    private String speed;
    private String priceLevel;
    private String spiciness;
    private String diningStyle;
    private String emotionalIntent;
}
