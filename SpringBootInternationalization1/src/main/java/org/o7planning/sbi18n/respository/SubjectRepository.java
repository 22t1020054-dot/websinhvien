package org.o7planning.sbi18n.respository;


import java.util.List;

import org.o7planning.sbi18n.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    Subject findBySubjectName(String subjectName);
    Subject findBySubjectCode(String subjectCode);
    List<Subject> findBySubjectNameContainingOrSubjectCodeContaining(String subjectNameKeyword, String descriptionKeyword);
}