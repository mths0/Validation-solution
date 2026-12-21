package com.mths0.lab5q3validation.Model;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EventCapacity {
    @NotNull(message = "Capacity is required")
    @Min(value = 25, message = "Capacity should be at least 25")
    private int capacity;
}
