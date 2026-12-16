package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String category;
    private double price;
    private int capacity;
    @ManyToOne
    private Instructor instructor;

    public Workshop(String title, String category, double price, int capacity,Instructor instructor) {
//        this.id = (long) (Math.random() * 1000);
        this.title=title;
        this.category=category;
        this.price=price;
        this.capacity=capacity;
        this.instructor=instructor;
    }
}
