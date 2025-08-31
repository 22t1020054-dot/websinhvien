package org.o7planning.sbi18n.respository;


import org.o7planning.sbi18n.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    List<Registration> findBySubjectId(Long subjectId);
    List<Registration> findByStudentId(Long studentId);
    List<Registration> findBySubjectIdAndApprovedTrue(Long subjectId);
    Page<Registration> findAll(Pageable pageable);

}