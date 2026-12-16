package mk.ukim.finki.wp.lab.service.impl;

import jakarta.transaction.Transactional;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.RegistrationRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import mk.ukim.finki.wp.lab.service.RegistrationService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final WorkshopRepository workshopRepository;

    public RegistrationServiceImpl(RegistrationRepository registrationRepository, WorkshopRepository workshopRepository) {
        this.registrationRepository = registrationRepository;
        this.workshopRepository = workshopRepository;
    }


    @Override
    @Transactional
    public Registration register(String workshopTitle, String participantName,
                                 String participantEmail, int numberOfSeats, String username) {


        if (workshopTitle == null || workshopTitle.isBlank() ||
                participantName == null || participantName.isBlank() ||
                participantEmail == null || participantEmail.isBlank() || numberOfSeats < 1) {

            throw new IllegalArgumentException("Invalid registration data");
        }

        Workshop workshop = workshopRepository.findByTitle(workshopTitle)
                .orElseThrow(() -> new IllegalArgumentException("Workshop not found"));

        if (registrationRepository.existsByUsernameAndWorkshop_Id(username,workshop.getId())){
            throw new IllegalArgumentException("Already registered for this workshop.");
        }

        if (workshop.getCapacity() < numberOfSeats) {
            throw new IllegalArgumentException("Not enough free seats");
        }

        workshop.setCapacity(workshop.getCapacity() - numberOfSeats);
        workshopRepository.save(workshop);

        return registrationRepository.save(
                new Registration(username, workshop, participantName, participantEmail, numberOfSeats));

    }

    @Override
    public List<Registration> findAllByUsername(String username) {
        return registrationRepository.findAllByUsername(username);
    }

    @Override
    @Transactional
    public void cancel(Long registrationId, String username) {

        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new IllegalArgumentException("Registration does not exist"));

        if (username == null || !username.equals(registration.getUsername())) {
            throw new org.springframework.security.access.AccessDeniedException(
                    "Registration belongs to another user");
        }

        Workshop workshop = registration.getWorkshop();
        workshop.setCapacity(workshop.getCapacity() + registration.getNumberOfSeats());
        workshopRepository.save(workshop);

        registrationRepository.delete(registration);

    }

    @Override
    public List<Registration> findAllByWorkshopId(Long workshopId) {
        return registrationRepository.findAllByWorkshop_Id(workshopId);
    }
}
