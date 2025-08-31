package org.o7planning.sbi18n.respository;

import java.util.List;

import org.o7planning.sbi18n.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;



public interface StudentRepository extends JpaRepository<Student, Long>{
	Student findByLastName(String lastName);
    Student findByEmail(String email);
    //student findByFirstNameContainingOrLastNameContaining(String keyword);
    List<Student> findByFirstNameContainingOrLastNameContaining(String firstName, String lastName);
    

}
