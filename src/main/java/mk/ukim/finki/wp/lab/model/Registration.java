package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String participantName;
    private String participantEmail;
    private int numberOfSeats;

    @ManyToOne
    private Workshop workshop;

    public Registration(String username, Workshop workshop, String participantName, String participantEmail, int numberOfSeats) {
        this.username=username;
        this.participantName = participantName;
        this.participantEmail = participantEmail;
        this.numberOfSeats = numberOfSeats;
        this.workshop = workshop;
    }
}
