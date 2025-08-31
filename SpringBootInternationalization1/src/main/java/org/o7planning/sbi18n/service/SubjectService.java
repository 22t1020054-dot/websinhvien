package org.o7planning.sbi18n.service;

import org.o7planning.sbi18n.entity.Subject;
import org.o7planning.sbi18n.entity.Subjectdto;

import java.util.List;

public interface SubjectService {
    List<Subjectdto> getAllSubjects();
    void saveSubject(Subjectdto subjectDto);
    Subjectdto getSubjectById(Long id);
    Subject updateSubject(Subjectdto subjectDto);
    void deleteSubjectById(Long id);
    List<Subjectdto> searchSubjects(String keyword);
    
    
}
