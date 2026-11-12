package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.Workshop;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


//private String title;
//private String category;
//private double price;
//private int capacity;


@Component
@AllArgsConstructor
public class DataHolder {

    public static List<Workshop> workshops = null;
    public static List<Registration> registrations = null;
    public static List<Instructor> instructors = null;

    @PostConstruct
    public void init(){

        registrations = new ArrayList<Registration>();
        workshops = new ArrayList<Workshop>();
        instructors = new ArrayList<Instructor>();


        instructors.add(new Instructor(1L, "John", "Smith", "john.smith@example.com", "Software Engineering"));
        instructors.add(new Instructor(2L, "Emily", "Johnson", "emily.johnson@example.com", "Database Systems"));
        instructors.add(new Instructor(3L, "Michael", "Brown", "michael.brown@example.com", "Artificial Intelligence"));
        //AI generirani se ovje  maka mi bese da pisam 10 na retrospektiva moev so eden for ama aj ------ v
        workshops.add(new Workshop("Introduction to Java", "Programming", 49.99, 30,instructors.getFirst()));
        workshops.add(new Workshop("Advanced Web Development", "Web", 89.99, 25,instructors.getFirst()));
        workshops.add(new Workshop("Data Science Fundamentals", "Data Science", 75.00, 40,instructors.getFirst()));
        workshops.add(new Workshop("UI/UX Design Masterclass", "Design", 59.50, 20,instructors.getFirst()));
        workshops.add(new Workshop("Cybersecurity Basics", "Security", 65.00, 35,instructors.getLast()));
        workshops.add(new Workshop("Cloud Computing with AWS", "Cloud", 99.99, 0,instructors.getLast()));
        workshops.add(new Workshop("Machine Learning Essentials", "AI", 120.00, 25,instructors.getLast()));
        workshops.add(new Workshop("Database Design & SQL", "Database", 45.00, 50,instructors.get(1)));
        workshops.add(new Workshop("Mobile App Development", "Mobile", 85.00, 20,instructors.get(1)));
        workshops.add(new Workshop("Git and Version Control", "Tools", 29.99, 45,instructors.get(1)));
    }

}
