package com.example.nurse;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Entity
@Getter
@Setter
@Table(name = "nursetable")
@AllArgsConstructor
@NoArgsConstructor
public class Nurse {

    @Id
    private String id;
    private String name;
    private String email;
    private Integer age;
}
