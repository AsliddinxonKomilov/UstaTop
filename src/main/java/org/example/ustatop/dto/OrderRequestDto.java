package org.example.ustatop.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class OrderRequestDto {
    private String title;
    private String description;
    private String address;
    private Double budget;
    private UUID categoryId;
}
