package com.example.assignment.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class task {

    private Integer id;
    private String title;
    private String description;
    private Integer priority;
    private Boolean completed;

    public @Nullable Object isCompleted() {
        return completed;
    }
}
