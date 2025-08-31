package org.o7planning.sbi18n.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import jakarta.persistence.*;

@Entity
@Table(name = "subjects")
@Data
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "subject_name", nullable = false)
    private String subjectName;

    @Column(name = "subject_code", nullable = false, unique = true)
    private String subjectCode;

    @Column(name = "description")
    private String description;

    // Getters and setters
    
    public Subject() {}

    public Subject(Long id, String subjectName, String subjectCode, String description) {
        this.id = id;
        this.subjectName = subjectName;
        this.subjectCode = subjectCode;
        this.description = description;
    }	
}
