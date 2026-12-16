package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import mk.ukim.finki.wp.lab.service.WorkshopService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkshopServiceImpl implements WorkshopService {

    private final WorkshopRepository workshopRepository;
    private final InstructorRepository instructorRepository;

    public WorkshopServiceImpl(WorkshopRepository workshopRepository, InstructorRepository instructorRepository) {
        this.workshopRepository = workshopRepository;
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Workshop> listAll() {
        return workshopRepository.findAll();
    }


    @Override
    public List<Workshop> search(String text, Double maxPrice) {

        return workshopRepository.findAll().stream()
                .filter(workshop -> text == null || text.isBlank()
                        || workshop.getTitle().toLowerCase().contains(text.toLowerCase()))
                .filter(workshop -> maxPrice == null || workshop.getPrice() <= maxPrice)
                .toList();

    }

    @Override
    public Workshop create(String title, String category, Double price, Integer capacity, Long instructorId) {

        validate(title, category, price, capacity);
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new IllegalArgumentException("Instructor not found"));

        return workshopRepository.save(new Workshop(title, category, price, capacity, instructor));
    }

    @Override
    public Workshop update(Long workshopId,String title, String category, Double price,Integer capacity,Long instructorId){

        validate(title, category, price, capacity);
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new IllegalArgumentException("Instructor not found"));
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new IllegalArgumentException("Workshop not found"));

        workshop.setTitle(title);
        workshop.setCategory(category);
        workshop.setPrice(price);
        workshop.setCapacity(capacity);
        workshop.setInstructor(instructor);

        return workshopRepository.save(workshop);

    }

    @Override
    public void deleteById(Long id) {
        workshopRepository.deleteById(id);
    }

    @Override
    public Optional<Workshop> findById(Long id) {
        return workshopRepository.findById(id);
    }

    private void validate(String title, String category, Double price, Integer capacity) {
        if (title == null || title.isBlank() || category == null || category.isBlank()) {
            throw new IllegalArgumentException("Title and category must not be empty");
        }
        if (price == null || price < 0 || capacity == null || capacity < 0) {
            throw new IllegalArgumentException("Price and capacity must not be negative");
        }
    }

    @Override
    public List<Workshop> findAllByInstructor(Long instructorId){

        return workshopRepository.findAllByInstructor_Id(instructorId);
    }

    @Override
    public boolean canEdit(Long workshopId, String username, boolean isAdmin) {

        if (isAdmin) return true;

        return username != null && workshopRepository.findById(workshopId)
                .map(workshop -> workshop.getInstructor() != null
                        && username.equals(workshop.getInstructor().getUsername()))
                .orElse(false);

    }

    @Override
    public List<Workshop> findAllByInstructor_Username(String username) {
        return workshopRepository.findAllByInstructor_Username(username);
    }

}
