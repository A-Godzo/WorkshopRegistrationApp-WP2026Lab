package mk.ukim.finki.wp.lab.repository.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.stereotype.Repository;

import javax.xml.crypto.Data;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Repository
public class InMemoryWorkshopRepository implements WorkshopRepository {
    @Override
    public Workshop save(Workshop workshop) {
        DataHolder.workshops.removeIf(w -> w.getId() == workshop.getId());

        DataHolder.workshops.add(workshop);

        return workshop;

    }

    @Override
    public List<Workshop> findAll() {
        return DataHolder.workshops;
    }



    @Override
    public Optional<Workshop> findByTitle(String title) {
        return DataHolder.workshops.stream()
                .filter(w -> w.getTitle().equals(title)).findFirst();
    }

    @Override
    public Optional<Workshop> findById(long workshopId) {
        return DataHolder.workshops.stream()
                .filter(w -> w.getId() == workshopId).findFirst();
    }

    @Override
    public List<Workshop> search(String text, Double maxPrice) {

        if (maxPrice == null){
            return DataHolder.workshops.stream()
                    .filter(w -> w.getTitle().toLowerCase().contains(text.toLowerCase())
                            || w.getCategory().toLowerCase().contains(text.toLowerCase())).toList();

        } else if (text == null || text.isEmpty()) {

            return DataHolder.workshops.stream()
                    .filter( w -> w.getPrice() <= maxPrice ).toList();

        }

        return DataHolder.workshops.stream()
                .filter( w -> w.getTitle().toLowerCase().contains(text.toLowerCase())
                        || w.getCategory().toLowerCase().contains(text.toLowerCase())
                        && w.getPrice() <= maxPrice ).toList();
    }

    @Override
    public void create(Workshop workshop) {
        DataHolder.workshops.add(workshop);
    }

    @Override
    public void deleteById(long id) {
        DataHolder.workshops.removeIf(workshop -> workshop.getId() == id);
    }

}
