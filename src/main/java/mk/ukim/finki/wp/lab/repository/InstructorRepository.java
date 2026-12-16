package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {
//    List<Instructor> findAll();
//    Optional<Instructor> findById(Long id);
}