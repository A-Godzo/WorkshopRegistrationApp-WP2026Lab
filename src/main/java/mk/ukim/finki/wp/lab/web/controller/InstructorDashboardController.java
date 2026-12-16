package mk.ukim.finki.wp.lab.web.controller;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.service.InstructorService;
import mk.ukim.finki.wp.lab.service.RegistrationService;
import mk.ukim.finki.wp.lab.service.WorkshopService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class InstructorDashboardController {

    public final WorkshopService workshopService;
    public final RegistrationService registrationService;

    public InstructorDashboardController(WorkshopService workshopService, RegistrationService registrationService) {
        this.workshopService = workshopService;
        this.registrationService = registrationService;
    }

    @GetMapping("/my-workshops")
    public String getMyWorkshops(Model model, HttpServletRequest request){

        List<Workshop> workshops =
                workshopService.findAllByInstructor_Username(request.getRemoteUser());

        Map<Long, Integer> registrationCounts = new HashMap<>();
        Map<Long, Integer> reservedSeatCounts = new HashMap<>();

        for (Workshop workshop : workshops) {
            List<Registration> registrations =
                    registrationService.findAllByWorkshopId(workshop.getId());

            registrationCounts.put(workshop.getId(), registrations.size());
            reservedSeatCounts.put(
                    workshop.getId(),
                    registrations.stream()
                            .mapToInt(Registration::getNumberOfSeats)
                            .sum()
            );
        }

        model.addAttribute("workshops", workshops);
        model.addAttribute("registrationCounts", registrationCounts);
        model.addAttribute("reservedSeatCounts", reservedSeatCounts);
        return "myWorkshops";
    }


    @GetMapping("/my-workshops/{id}/participants")
    public String getParticipants(@PathVariable Long id, Model model, HttpServletRequest request) {


        if(!workshopService.canEdit(id,request.getRemoteUser(),false)){
            throw new org.springframework.security.access.AccessDeniedException(
                    "You cannot view participants for this workshop");
        }

        Workshop workshop = workshopService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Workshop not found"));

        model.addAttribute("workshop", workshop);
        model.addAttribute("registrations",
                registrationService.findAllByWorkshopId(id));

        return "workshopParticipants";
    }

}
