package org.o7planning.sbi18n.service.impl;

import org.o7planning.sbi18n.entity.Registration;
import org.o7planning.sbi18n.entity.RegistrationDTO;
import org.o7planning.sbi18n.entity.Student;
import org.o7planning.sbi18n.entity.Subject;
import org.o7planning.sbi18n.respository.RegistrationRepository;
import org.o7planning.sbi18n.respository.StudentRepository;
import org.o7planning.sbi18n.respository.SubjectRepository;
import org.o7planning.sbi18n.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RegistrationServiceImpl implements RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public List<RegistrationDTO> getAllRegistrations() {
        return registrationRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RegistrationDTO saveRegistration(RegistrationDTO registrationDTO) {
        Registration registration = convertToEntity(registrationDTO);
        registration.setRegistrationDate(new Date()); // Set registration date to current date
        Registration savedRegistration = registrationRepository.save(registration);
        return convertToDTO(savedRegistration);
    }

    @Override
    public void deleteRegistration(Long id) {
        registrationRepository.deleteById(id);
    }

    @Override
    public void approveRegistration(Long id) {
        Registration registration = registrationRepository.findById(id).orElseThrow();
        registration.setApproved(true);
        registrationRepository.save(registration);
    }

    @Override
    public List<RegistrationDTO> getRegistrationsBySubject(Long subjectId) {
        return registrationRepository.findBySubjectIdAndApprovedTrue(subjectId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<RegistrationDTO> getRegistrationsByStudent(Long studentId) {
        return registrationRepository.findByStudentId(studentId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Page<RegistrationDTO> getPaginatedRegistrations(Pageable pageable) {
        Page<Registration> registrationPage = registrationRepository.findAll(pageable);
        List<RegistrationDTO> registrationDTOs = registrationPage.getContent().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return new PageImpl<>(registrationDTOs, pageable, registrationPage.getTotalElements());
    }

    private RegistrationDTO convertToDTO(Registration registration) {
        RegistrationDTO registrationDTO = new RegistrationDTO();
        registrationDTO.setId(registration.getId());
        registrationDTO.setStudentId(registration.getStudent().getId());
        registrationDTO.setSubjectId(registration.getSubject().getId());
        registrationDTO.setRegistrationDate(registration.getRegistrationDate());
        registrationDTO.setApproved(registration.isApproved());

        // Add student and subject names to DTO for display purposes
        registrationDTO.setStudentName(registration.getStudent().getFirstName() + " " + registration.getStudent().getLastName());
        registrationDTO.setSubjectName(registration.getSubject().getSubjectName());

        return registrationDTO;
    }

    private Registration convertToEntity(RegistrationDTO registrationDTO) {
        Registration registration = new Registration();
        registration.setId(registrationDTO.getId());

        Student student = studentRepository.findById(registrationDTO.getStudentId()).orElse(null);
        Subject subject = subjectRepository.findById(registrationDTO.getSubjectId()).orElse(null);
        registration.setStudent(student);
        registration.setSubject(subject);
        registration.setApproved(registrationDTO.isApproved());

        return registration;
    }
}
