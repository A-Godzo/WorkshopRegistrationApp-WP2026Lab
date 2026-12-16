package mk.ukim.finki.wp.lab.model;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String username;
    private String name;
    private String surname;
    private String email;
    private String expertise;

    @OneToMany(mappedBy = "instructor")
    private List<Workshop> workshops;

    public Instructor(String username, String name, String surname, String email, String expertise) {
        this.username=username;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.expertise = expertise;
    }
}
