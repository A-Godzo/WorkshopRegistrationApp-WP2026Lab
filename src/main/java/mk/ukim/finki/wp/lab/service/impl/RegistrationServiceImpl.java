package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.repository.RegistrationRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import mk.ukim.finki.wp.lab.service.RegistrationService;
import org.springframework.stereotype.Service;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final WorkshopRepository workshopRepository;

    public RegistrationServiceImpl(RegistrationRepository registrationRepository, WorkshopRepository workshopRepository) {
        this.registrationRepository = registrationRepository;
        this.workshopRepository = workshopRepository;
    }


    @Override
    public Registration register(String workshopTitle, String participantName,
                                 String participantEmail, int numberOfSeats) {

        if (workshopTitle == null || workshopTitle.isEmpty() ||
                participantName == null || participantName.isEmpty() ||
                participantEmail == null || participantEmail.isEmpty() || numberOfSeats < 1){

            throw new IllegalArgumentException();
        }
        else if (workshopRepository.findByTitle(workshopTitle).isEmpty()){
            throw new IllegalArgumentException();
        }
        else if(workshopRepository.findByTitle(workshopTitle).get().getCapacity() < numberOfSeats){

            throw new IllegalArgumentException("Not enough free seats");
        }

        workshopRepository.findByTitle(workshopTitle).get().setCapacity(workshopRepository.findByTitle(workshopTitle).get().getCapacity()-1);
        Registration registration = new Registration(workshopTitle,participantName,participantEmail,numberOfSeats);
        return this.registrationRepository.save(registration);

    }
}
