package org.o7planning.sbi18n.service;


import java.util.List;


import org.o7planning.sbi18n.entity.RegistrationDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;



public interface RegistrationService {
    List<RegistrationDTO> getAllRegistrations();
    RegistrationDTO saveRegistration(RegistrationDTO registrationDTO);
    void deleteRegistration(Long id);
    void approveRegistration(Long id);
    List<RegistrationDTO> getRegistrationsBySubject(Long subjectId);
    List<RegistrationDTO> getRegistrationsByStudent(Long studentId); // Thêm phương thức này
    Page<RegistrationDTO> getPaginatedRegistrations(Pageable pageable);

}