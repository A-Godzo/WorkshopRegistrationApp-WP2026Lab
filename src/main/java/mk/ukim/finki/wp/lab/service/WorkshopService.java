package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Workshop;
import org.hibernate.dialect.sql.ast.SqlAstTranslatorWithOnDuplicateKeyUpdate;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

public interface WorkshopService {
    List<Workshop> listAll();
    List<Workshop> search(String text, Double maxPrice);
    Optional<Workshop> findById(Long id);
    Workshop create(String title, String category, Double price, Integer capacity, Long instructorId);
    Workshop update(Long id, String title, String category, Double price, Integer capacity, Long instructorId);
    void deleteById(Long id);
    List<Workshop> findAllByInstructor(Long instructorId);
    boolean canEdit (Long workshopId, String username, boolean isAdmin);
    List<Workshop> findAllByInstructor_Username(String username);

}