package org.o7planning.sbi18n.service.impl;

import org.o7planning.sbi18n.entity.Subject;
import org.o7planning.sbi18n.entity.Subjectdto;
import org.o7planning.sbi18n.respository.SubjectRepository;
import org.o7planning.sbi18n.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;

    @Autowired
    public SubjectServiceImpl(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Override
    public List<Subjectdto> getAllSubjects() {
        List<Subject> subjects = subjectRepository.findAll();
        return subjects.stream().map(subject -> new Subjectdto(
                subject.getId(),
                subject.getSubjectName(),
                subject.getSubjectCode(),
                subject.getDescription()
        )).collect(Collectors.toList());
    }

    @Override
    public void saveSubject(Subjectdto subjectDto) {
        Subject subject = new Subject();
        subject.setSubjectName(subjectDto.getSubjectName());
        subject.setSubjectCode(subjectDto.getSubjectCode());
        subject.setDescription(subjectDto.getDescription());
        subjectRepository.save(subject);
    }

    @Override
    public Subjectdto getSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id).orElse(null);
        if (subject == null) {
            return null;
        }
        return new Subjectdto(
                subject.getId(),
                subject.getSubjectName(),
                subject.getSubjectCode(),
                subject.getDescription()
        );
    }

    @Override
    public Subject updateSubject(Subjectdto subjectDto) {
        Subject subject = subjectRepository.findById(subjectDto.getId()).orElse(null);
        if (subject == null) {
            return null;
        }
        subject.setSubjectName(subjectDto.getSubjectName());
        subject.setSubjectCode(subjectDto.getSubjectCode());
        subject.setDescription(subjectDto.getDescription());
        return subjectRepository.save(subject);
    }

    @Override
    public void deleteSubjectById(Long id) {
        subjectRepository.deleteById(id);
    }

    @Override
    public List<Subjectdto> searchSubjects(String keyword) {
        List<Subject> subjects = subjectRepository.findBySubjectNameContainingOrSubjectCodeContaining(keyword, keyword);
        return subjects.stream().map(subject -> new Subjectdto(
                subject.getId(),
                subject.getSubjectName(),
                subject.getSubjectCode(),
                subject.getDescription()
        )).collect(Collectors.toList());
    }
    
   
}
