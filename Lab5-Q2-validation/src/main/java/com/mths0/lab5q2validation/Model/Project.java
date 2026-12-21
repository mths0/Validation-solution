package com.mths0.lab5q2validation.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
@AllArgsConstructor
public class Project {

    public static String notStarted = "Not Started";
    public static String inProgress = "In Progress";
    public static String completed  = "Completed";

    @NotEmpty(message = "id should not be empty")
    @Length(min = 2, message = "id length must be at least 2")
    private String id;

    @NotEmpty(message = "title should not be empty")
    @Length(min = 8, max = 20, message = "title length must be between 8 and 20")
    private String title;

    @NotEmpty(message = "description should not be empty")
    @Length(min = 15, message = "description length must be at least 15")
    private String description;

    @NotEmpty(message = "status should not be empty")
    @Pattern(regexp = "(Not Started|In Progress|Completed)", message = "status must from this list [Not Started, In Progress, Completed]")
    private String status;

    @NotEmpty(message = "company name should not be empty")
    @Length(min = 6, message = "company name length must be at least 6")
    private String companyName;
}
