package mk.ukim.finki.wp.lab.web.controller;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.service.RegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MyRegistrationController {

    private final RegistrationService registrationService;

    public MyRegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/my-registrations")
    public String getMyRegistrations(Model model, HttpServletRequest request){

        List<Registration> registrations = registrationService.findAllByUsername(request.getRemoteUser());

        model.addAttribute("registrations", registrations);

        return "myRegistrations";
    }

    @PostMapping("/my-registrations/{id}/cancel")
    public String cancelRegistration(@PathVariable Long id, HttpServletRequest request){

        registrationService.cancel(id,request.getRemoteUser());

        return "redirect:/my-registrations";
    }
}
