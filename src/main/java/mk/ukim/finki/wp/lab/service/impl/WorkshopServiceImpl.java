package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import mk.ukim.finki.wp.lab.service.WorkshopService;
import org.springframework.stereotype.Service;

import java.util.List;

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
        return workshopRepository.search(text, maxPrice);
    }

    @Override
    public void create(String title, String category, Double price, Integer capacity, Long instructorId) {

        if (price!=null && capacity!=null && title!=null && category!=null && price>=0 && capacity>=0 && instructorRepository.findById(instructorId).isPresent()){

            Workshop w = new Workshop(title,category,price,capacity,instructorRepository.findById(instructorId).get());

            workshopRepository.create(w);

        }else {
            throw new IllegalArgumentException("Workshop not created. A wrong parameter has been inserted");
        }

    }

    @Override
    public void edit(Long workshopId,String title, String category, Double price,Integer capacity,Long instructorId){

        if (title!=null && category!=null
                && price!=null && capacity!=null
                && price>=0 && capacity>=0 &&
                workshopRepository.findById(workshopId).isPresent()){

           Workshop w = workshopRepository.findById(workshopId).orElse(null);
           w.setTitle(title);
           w.setCategory(category);
           w.setPrice(price);
           w.setCapacity(capacity);
           w.setInstructor(instructorRepository.findById(instructorId).orElse(null));
           this.workshopRepository.save(w);

        }else {
            throw new IllegalArgumentException("Workshop not created. A wrong parameter has been inserted");
        }

    }

    @Override
    public void deleteById(long id) {

        workshopRepository.deleteById(id);

    }

    @Override
    public List<Workshop> findById(long id) {
        return workshopRepository.findById(id).stream().toList();
    }

}
