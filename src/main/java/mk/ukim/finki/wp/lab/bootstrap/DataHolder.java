package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


//private String title;
//private String category;
//private double price;
//private int capacity;


@Component
@AllArgsConstructor
//@Profile("dev")
public class DataHolder {

    private final WorkshopRepository workshopRepository;
    private final InstructorRepository instructorRepository;

    @PostConstruct
    public void init(){

        if (this.instructorRepository.count() == 0){

        instructorRepository.save(new Instructor( "john.smith", "John", "Smith", "john.smith@example.com", "Software Engineering"));
        instructorRepository.save(new Instructor( "emily.johnson","Emily", "Johnson", "emily.johnson@example.com", "Database Systems"));
        instructorRepository.save(new Instructor( "michael.brown","Michael", "Brown", "michael.brown@example.com", "Artificial Intelligence"));

        }

        if (this.workshopRepository.count() == 0){

            List<Instructor> ins = instructorRepository.findAll();

            workshopRepository.save(new Workshop("Introduction to Java", "Programming", 49.99, 30,ins.getFirst()));
            workshopRepository.save(new Workshop("Advanced Web Development", "Web", 89.99, 25,ins.getFirst()));
            workshopRepository.save(new Workshop("Data Science Fundamentals", "Data Science", 75.00, 40,ins.get(0)));
            workshopRepository.save(new Workshop("UI/UX Design Masterclass", "Design", 59.50, 20,ins.get(0)));
            workshopRepository.save(new Workshop("Cybersecurity Basics", "Security", 65.00, 35,ins.get(2)));
            workshopRepository.save(new Workshop("Cloud Computing with AWS", "Cloud", 99.99, 0,ins.get(2)));
            workshopRepository.save(new Workshop("Machine Learning Essentials", "AI", 120.00, 25,ins.get(2)));
            workshopRepository.save(new Workshop("Database Design & SQL", "Database", 45.00, 50,ins.get(1)));
            workshopRepository.save(new Workshop("Mobile App Development", "Mobile", 85.00, 20,ins.get(1)));
            workshopRepository.save(new Workshop("Git and Version Control", "Tools", 29.99, 45,ins.get(1)));

        }

        //AI generirani se ovje  maka mi bese da pisam 10 na retrospektiva moev so eden for ama aj ------ v
    }

}
