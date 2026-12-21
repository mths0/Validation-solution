package com.mths0.lab5q2validation.Controller;

import com.mths0.lab5q2validation.Api.ApiResponse;
import com.mths0.lab5q2validation.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/create")
    public ResponseEntity<?> createProject(@RequestBody @Valid Project project, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(message));
        }
        projects.add(project);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project was created successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getProjects() {
        return ResponseEntity.status(HttpStatus.OK).body(projects);
    }

    // check status
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProject(@PathVariable String id, @RequestBody @Valid Project project, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(message));
        }

        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {

                if (projects.get(i).getStatus().equals(Project.notStarted)) {
                    if (project.getStatus().equals(Project.notStarted) || project.getStatus().equals(Project.completed)) {
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Not started Projects can be only updated to In Progress."));
                    }

                } else if (projects.get(i).getStatus().equals(Project.inProgress)) {
                    if (project.getStatus().equals(Project.inProgress)) {
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("In progress Projects can be only updated to Not Started or Completed."));
                    }
                    projects.set(i, project);
                    return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project was updated successfully."));
                } else {

                    if (project.getStatus().equals(Project.notStarted) || project.getStatus().equals(Project.completed)) {
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Completed Projects can be only updated to In Progress."));
                    }
                }
                projects.set(i, project);
                return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project was updated successfully."));

            }

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Project was not found."));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable String id) {

        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {
                projects.remove(i);
                return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project was deleted successfully"));
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Project was not found."));

    }

    @PutMapping("/update-status/{id}")
    public ResponseEntity<?> updateProjectStatus(@PathVariable String id) {

        for (Project project : projects) {
            if (project.getId().equals(id)) {

                if (project.getStatus().equals(Project.notStarted)) {
                    project.setStatus(Project.inProgress);
                    return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project status was updated to In Progress successfully"));

                }
                if (project.getStatus().equals(Project.inProgress)) {
                    project.setStatus(Project.completed);
                    return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project status was updated to Completed successfully"));
                }
                if (project.getStatus().equals(Project.completed)) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Project status is already Completed"));
                }

            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Project was not found."));
    }

    @GetMapping("/search-by-title/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title) {
        for (Project project : projects) {
            if (project.getTitle().equalsIgnoreCase(title))
                return ResponseEntity.status(HttpStatus.OK).body(project);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("No project was found"));
    }

    @GetMapping("/search-projects-by-company-name/{companyName}")
    public ResponseEntity<?> getAllProjectsForCompany(@PathVariable String companyName) {
        ArrayList<Project> companyProjects = new ArrayList<>();

        for (Project project : projects) {
            if (project.getCompanyName().equalsIgnoreCase(companyName)) {
                companyProjects.add(project);
            }
        }
        return ResponseEntity.status(HttpStatus.OK).body(companyProjects);
    }


}
