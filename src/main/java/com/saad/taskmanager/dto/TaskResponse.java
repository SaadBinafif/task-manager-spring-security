package com.saad.taskmanager.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class TaskResponse
{
    private Long id;
    private String title;
    private String description;
    private boolean completed;
    private String ownerUsername;
}