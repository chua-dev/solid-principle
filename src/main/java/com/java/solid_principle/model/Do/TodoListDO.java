package com.java.solid_principle.model.Do;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Todolist Data Object
 * Persistent Layer
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TodoListDO {

    private String name;

    private String description;
}
