package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.service.InstructorService;
import mk.ukim.finki.wp.lab.service.WorkshopService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpServletRequest;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

@Controller
public class WorkshopController {

    private final WorkshopService workshopService;
    private final InstructorService instructorService;

    public WorkshopController(WorkshopService workshopService, InstructorService instructorService) {
        this.workshopService = workshopService;
        this.instructorService = instructorService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/workshops";
    }

    @GetMapping("/workshops")
    public String getWorkshopsPage(@RequestParam(required = false) String text,
                                   @RequestParam(required = false) Double maxPrice,
                                   @RequestParam(required = false) String errorMessage,
                                   @RequestParam(required = false) Long instructorId,
                                   HttpServletRequest request,
                                   Model model){



        if (text != null && text.isBlank()) {
            text = null;
        }

        if (instructorId != null){
            model.addAttribute("workshops", workshopService.findAllByInstructor(instructorId));
        }
        else if (text == null && maxPrice == null) {
            model.addAttribute("workshops", workshopService.listAll());
        } else {
            model.addAttribute("workshops", workshopService.search(text, maxPrice));
        }

        model.addAttribute("instructors",instructorService.findAll());
        model.addAttribute("selectedInstructorId", instructorId);

        if (errorMessage != null && !errorMessage.isBlank()) {
            model.addAttribute("errorMessage", errorMessage);
        }

        model.addAttribute("currentUsername",request.getRemoteUser());

        return "listWorkshops";
    }

    @GetMapping("/workshops/workshop-form")
    public String getAddWorkshopPage(HttpServletRequest request ,Model model) {

        String user = request.getRemoteUser();

        if(request.isUserInRole("ADMIN")) {
            model.addAttribute("instructors", instructorService.findAll());
        }
        else{
            model.addAttribute("currentInstructor",
                    instructorService.findByUsername(request.getRemoteUser())
                            .orElseThrow(() ->
                                    new AccessDeniedException("Instructor account not found")));
        }
        return "workshop-form";
    }

    @GetMapping("/workshops/workshop-form/{id}")
    public String getEditWorkshopForm(@PathVariable Long id,
                                      Model model,
                                      HttpServletRequest request) {

        if (!workshopService.canEdit(
                id, request.getRemoteUser(), request.isUserInRole("ADMIN"))) {
            throw new AccessDeniedException("You cannot edit this workshop");
        }

        Optional<Workshop> workshop = workshopService.findById(id);

        if (workshop.isEmpty()) {
            return "redirect:/workshops?errorMessage=WorkshopNotFound";
        }

        model.addAttribute("workshop", workshop.get());

        if(request.isUserInRole("ADMIN")) {
            model.addAttribute("instructors", instructorService.findAll());
        }
        else{
            model.addAttribute("currentInstructor",workshop.get().getInstructor());
        }
        return "workshop-form";
    }

    @PostMapping("/workshops/add")
    public String saveWorkshop(@RequestParam String title,
                               @RequestParam String category,
                               @RequestParam Double price,
                               @RequestParam Integer capacity,
                               @RequestParam(required = false) Long instructorId,
                               HttpServletRequest request){


        try{
            Long assignedInstructorId = resolveInstructorId(instructorId, request);
            workshopService.create(title, category, price, capacity, assignedInstructorId);
        }catch (IllegalArgumentException e){
            return redirectWithError(e.getMessage());
        }

        return "redirect:/workshops";
    }

    private String redirectWithError(String message) {
        return "redirect:/workshops?errorMessage=" + URLEncoder.encode(message, StandardCharsets.UTF_8);
    }

    @PostMapping("/workshops/edit/{workshopId}")
    public String editWorkshop(@PathVariable Long workshopId,
                               @RequestParam String title,
                               @RequestParam String category,
                               @RequestParam Double price,
                               @RequestParam Integer capacity,
                               @RequestParam(required = false) Long instructorId,
                               HttpServletRequest request){

        if (!workshopService.canEdit(
                workshopId, request.getRemoteUser(), request.isUserInRole("ADMIN"))) {
            throw new AccessDeniedException("You cannot edit this workshop");
        }

        try{
            Long assignedInstructorId = resolveInstructorId(instructorId, request);
            workshopService.update(workshopId,title,category,price,capacity,assignedInstructorId);
        }catch (IllegalArgumentException e){
            return redirectWithError(e.getMessage());
        }
        return "redirect:/workshops";

    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/workshops/delete/{id}")
    public String deleteWorkshop(@PathVariable Long id){
        try {
            workshopService.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            return redirectWithError("Cannot delete a workshop that has registrations");
        }
        return "redirect:/workshops";
    }

    private Long resolveInstructorId(Long submittedId, HttpServletRequest request){

        if(request.isUserInRole("INSTRUCTOR")){

            return instructorService.findByUsername(request.getRemoteUser())
                    .orElseThrow( () -> new AccessDeniedException("Instructor account not found"))
                    .getId();

        }

        if(submittedId==null){
            throw new IllegalArgumentException("Please select an instructor");
        }

        return submittedId;

    }

}
