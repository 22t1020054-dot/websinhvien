package org.o7planning.sbi18n.entity;

import org.o7planning.sbi18n.entity.Student;
import org.o7planning.sbi18n.entity.Subject;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.Date;

@Data
public class RegistrationDTO {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    private Long subjectId;
    private Date registrationDate;
    private boolean approved;
    
    private String studentName;
    private String subjectName;
   
    // Constructors, Getters, Setters
    public RegistrationDTO() {
    }
    public RegistrationDTO(Long studentId, Long subjectId, Date registrationDate ,String studentName ,String subjectName,boolean approved ) {
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.registrationDate = registrationDate;
        this.approved = approved;
        this.studentName = studentName;
        this.subjectName = subjectName;
        
    }

    // Getter and Setter for subjectId
    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }
}

