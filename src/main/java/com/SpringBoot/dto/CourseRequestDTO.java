package com.SpringBoot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CourseRequestDTO {
	  
	    @NotBlank(message = "Course title is required ")
	    private String title;


        @NotBlank(message = "Course description is required")
	    private String description;
        

        @NotBlank(message = "Instructor name is required")
	    private String instructor;

	    
	    @Positive(message = "Course duration must be greater than zero")
	    private Integer duration;


        @PositiveOrZero(message = "Course price cannot be negative")
	    private Double price;
}
