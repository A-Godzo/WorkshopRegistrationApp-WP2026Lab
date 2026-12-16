//package mk.ukim.finki.wp.lab.repository.impl;
//
//import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
//import mk.ukim.finki.wp.lab.model.Workshop;
//import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
//import org.springframework.stereotype.Repository;
//
//import javax.xml.crypto.Data;
//import java.util.List;
//import java.util.Locale;
//import java.util.Optional;
//
//@Repository
//public class InMemoryWorkshopRepository implements WorkshopRepository {
//    @Override
//    public Workshop save(Workshop workshop) {
//        for (int i = 0; i < DataHolder.workshops.size(); i++) {
//            if (DataHolder.workshops.get(i).getId().equals(workshop.getId())) {
//                DataHolder.workshops.set(i, workshop);
//                return workshop;
//            }
//        }
//        DataHolder.workshops.add(workshop);
//        return workshop;
//
//    }
//
//    @Override
//    public List<Workshop> findAll() {
//        return DataHolder.workshops;
//    }
//
//
//
//    @Override
//    public Optional<Workshop> findByTitle(String title) {
//        return DataHolder.workshops.stream()
//                .filter(w -> w.getTitle().equals(title)).findFirst();
//    }
//
//    @Override
//    public Optional<Workshop> findById(Long workshopId) {
//        return DataHolder.workshops.stream()
//                .filter(w -> w.getId().equals(workshopId)).findFirst();
//    }
//
//    @Override
//    public List<Workshop> search(String text, Double maxPrice) {
//
//        return DataHolder.workshops.stream()
//                .filter(w -> text == null || text.isBlank()
//                        || w.getTitle().toLowerCase().contains(text.toLowerCase())
//                        || w.getCategory().toLowerCase().contains(text.toLowerCase()))
//                .filter(w -> maxPrice == null || w.getPrice() <= maxPrice)
//                .toList();
//    }
//
//
//    @Override
//    public void deleteById(Long id) {
//        DataHolder.workshops.removeIf(workshop -> workshop.getId().equals(id));
//    }
//
//}
