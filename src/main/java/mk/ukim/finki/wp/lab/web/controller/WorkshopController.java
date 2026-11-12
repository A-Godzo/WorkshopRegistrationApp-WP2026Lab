package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.service.InstructorService;
import mk.ukim.finki.wp.lab.service.WorkshopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Controller
public class WorkshopController {

    private final WorkshopService workshopService;
    private final InstructorService instructorService;

    public WorkshopController(WorkshopService workshopService, InstructorService instructorService) {
        this.workshopService = workshopService;
        this.instructorService = instructorService;
    }

    @GetMapping({"/workshops","/"})
    public String getWorkshopsPage(@RequestParam(required = false) String text,
                                   @RequestParam(required = false) Double maxPrice,
                                   @RequestParam(required = false) String errorMessage,
                                   Model model){

        if(text == null && maxPrice == null){
            model.addAttribute("workshops",workshopService.listAll());

        }else {
            model.addAttribute("workshops", workshopService.search(text, maxPrice));
        }

        model.addAttribute("errorMessage",errorMessage);
        
        return "listWorkshops.html";
    }

    @PostMapping("/workshops/add")
    public String saveWorkshop(@RequestParam String title,
                               @RequestParam String category,
                               @RequestParam Double price,
                               @RequestParam Integer capacity,
                               @RequestParam Long instructorId){


        try{

            workshopService.create(title, category, price, capacity, instructorId);

        }catch (IllegalArgumentException e){

            String message = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);

            return "/workshops?errorMessage="+message;
        }

        return "redirect:/workshops";
    }
    @GetMapping("/workshops/add")
    public String addPage(Model model) {
        model.addAttribute("instructors", instructorService.findAll());
        return "workshop-form";
    }

    @PostMapping("/workshops/edit/{workshopId}")
    public String editWorkshop(@PathVariable Long workshopId,
                               @RequestParam String title,
                               @RequestParam String category,
                               @RequestParam Double price,
                               @RequestParam Integer capacity,
                               @RequestParam Long instructorId){
        try{

            workshopService.edit(workshopId,title,category,price,capacity,instructorId);

        }catch (IllegalArgumentException e){

            String message = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);

            return "/workshops?errorMessage="+message;
        }

        return "redirect:/workshops";

    }

    @GetMapping("/workshops/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        model.addAttribute("workshop", workshopService.findById(id));
        model.addAttribute("instructors", instructorService.findAll());
        return "workshop-form";
    }

    @PostMapping("/workshops/delete/{id}")
    public String deleteWorkshop(@PathVariable Long id){

        workshopService.deleteById(id);


        return "redirect:/workshops";
    }


}
