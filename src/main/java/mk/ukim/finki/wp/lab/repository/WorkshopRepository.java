package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Workshop;

import java.util.List;
import java.util.Optional;

public interface WorkshopRepository {
    Workshop save (Workshop workshop);
    List<Workshop> findAll();
    Optional<Workshop> findByTitle(String title);
    Optional<Workshop> findById(long workshopId);
    List<Workshop> search(String text, Double maxPrice);
    void create(Workshop workshop);
    void deleteById(long id);
}