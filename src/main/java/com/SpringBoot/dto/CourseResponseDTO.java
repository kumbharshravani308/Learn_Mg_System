package com.SpringBoot.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CourseResponseDTO {
	private Long id;
    private String title;
    private String description;
    private String instructor;
    private Integer duration;
    private Double price;
}
