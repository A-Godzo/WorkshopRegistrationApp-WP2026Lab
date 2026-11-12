package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Workshop;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface WorkshopService {
    List<Workshop> listAll();
    List<Workshop> search(String text, Double maxPrice);
    void create(String title, String category, Double price,Integer capacity,Long instructorId);
    void edit(Long workshopId,String title, String category, Double price,Integer capacity,Long instructorId);
    void deleteById(long id);
    List<Workshop> findById(long id);

}