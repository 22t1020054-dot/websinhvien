package org.o7planning.sbi18n.service;

import org.o7planning.sbi18n.entity.Student;

import org.o7planning.sbi18n.entity.Studentdto;
import org.o7planning.sbi18n.entity.Subject;
import org.o7planning.sbi18n.entity.Subjectdto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
	List<Student> getAllStudents();
    void saveStudent(Studentdto studentDto);
    Student getStudentById(Long id);
    Student updateStudent(Student student);
    void deleteStudentById(Long id);
    boolean isLastNameUnique(String lastName);
    boolean isEmailUnique(String email);
    List<Student> searchStudents(String keyword);
    Page<Student> findPaginated(Pageable pageable);
    
    List<Subject> getAllSubjects();
}
