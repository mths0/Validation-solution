package com.mths0.lab5q3validation.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event {

    @NotEmpty(message = "id is required")
    @Length(min = 2, message = "id length should be at least 2")
    private String id;

    @NotEmpty(message = "description is required")
    @Length(min = 15, message = "description length should be at least 15")
    private String description;

    @NotNull(message = "capacity is required")
    @Positive(message = "capacity must be positive")
    @Min(value = 25, message = "capacity must be at least 25")
    private int capacity;

    @FutureOrPresent(message = "start date must be in the future or present")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")

    private LocalDateTime startDate;

    @Future(message = "end date must be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime endDate;

}
