package com.mths0.lab5q3validation.Controller;

import com.mths0.lab5q3validation.Api.ApiResponse;
import com.mths0.lab5q3validation.Model.EventCapacity;
import com.mths0.lab5q3validation.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {


    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/create")
    public ResponseEntity<?> createEvent(@RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
        events.add(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("Event was created successfully."));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getEvents() {
        return ResponseEntity.status(HttpStatus.OK).body(events);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable String id, @RequestBody @Valid Event updatedEvent) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equals(id)) {
                events.set(i, updatedEvent);
                return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Event was updated successfully."));
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Event was not found."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable String id) {
        for (Event event : events) {
            if (event.getId().equalsIgnoreCase(id)) {
                events.remove(event);
                return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Event was deleted successfully."));
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Event was not found."));
    }

    @PutMapping("/change-capacity/{id}")
    public ResponseEntity<?> changeCapacity(@PathVariable String id, @RequestBody @Valid EventCapacity capacity, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }

//        if (capacity.getCapacity() <= 0) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Invalid capacity please use positive numbers."));
//        }
        for (Event event : events) {
            if (event.getId().equalsIgnoreCase(id)) {
                event.setCapacity(capacity.getCapacity());
                return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Event capacity was updated successfully."));
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Event was not found."));
    }

    @GetMapping("search-by-id/{id}")
    public ResponseEntity<?> searchById(@PathVariable String id) {

        for (Event event : events) {
            if (event.getId().equalsIgnoreCase(id)) {
                return ResponseEntity.status(HttpStatus.OK).body(event);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Event was not found."));
    }

}
