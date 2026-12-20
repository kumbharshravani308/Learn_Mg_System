package com.SpringBoot.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EnrollmentRequestDTO {

    @NotNull
    private Long studentId;

    @NotNull
    private Long courseId;
}
