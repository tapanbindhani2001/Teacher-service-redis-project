package com.tapan.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Document(collection = "teacher_collection")
public class Teacher implements Serializable {
    @Id
    private String id;
    @NotBlank(message = "Name can't be blank")
    @NotNull(message = "Name is Mandatory")
    private String name;
    @NotNull(message = "subject is Mandatory")
    private String subject;
    @NotNull(message = "Mobile number is Mandatory")
    @NotBlank(message = "Mobile number can't be blank")
    private String mob;
}
