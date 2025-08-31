package org.o7planning.sbi18n.service.impl;


import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

import org.o7planning.sbi18n.entity.Student;
import org.o7planning.sbi18n.entity.Studentdto;
import org.o7planning.sbi18n.entity.Subject;
import org.o7planning.sbi18n.entity.Subjectdto;
import org.o7planning.sbi18n.respository.StudentRepository;
import org.o7planning.sbi18n.respository.SubjectRepository;
import org.o7planning.sbi18n.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository, SubjectRepository subjectRepository) {
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }
    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public void saveStudent(Studentdto studentDto) {
        Student student = new Student();
        student.setFirstName(studentDto.getFirstName());
        student.setLastName(studentDto.getLastName());
        student.setEmail(studentDto.getEmail());
        student.setImageUrl(studentDto.getImageUrl());
        studentRepository.save(student);
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudentById(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public boolean isLastNameUnique(String lastName) {
        return studentRepository.findByLastName(lastName) == null;
    }

    @Override
    public boolean isEmailUnique(String email) {
        return studentRepository.findByEmail(email) == null;
    }

    @Override
    public List<Student> searchStudents(String keyword) {
        return studentRepository.findByFirstNameContainingOrLastNameContaining(keyword, keyword);
    }

    @Override
    public Page<Student> findPaginated(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
    
    private Student convertDTOToEntity(Studentdto studentDTO) {
        Student student = new Student();
        student.setId(studentDTO.getId());
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setEmail(studentDTO.getEmail());
        student.setImageUrl(studentDTO.getImageUrl());
        return student;
    }
}