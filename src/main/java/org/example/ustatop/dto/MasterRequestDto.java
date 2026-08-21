package org.example.ustatop.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class MasterRequestDto {
    private UUID categoryId;
    private int experienceYears;
    private String about;
    private Double price;
}