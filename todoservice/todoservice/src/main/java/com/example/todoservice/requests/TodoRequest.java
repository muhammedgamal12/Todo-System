package com.example.todoservice.requests;


import com.example.todoservice.models.Priority;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TodoRequest {

    String title;
    String description;
    Priority priority;


}
