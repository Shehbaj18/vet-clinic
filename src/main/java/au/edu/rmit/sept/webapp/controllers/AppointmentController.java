package au.edu.rmit.sept.webapp.controllers;

import au.edu.rmit.sept.webapp.models.Appointment;
import au.edu.rmit.sept.webapp.services.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // @GetMapping("/appointments")
    // public String getAppointments(Model model) {
    //     model.addAttribute("appointments", appointmentService.getAllAppointments());
    //     return "appointment"; // Corresponding Thymeleaf view
    // }

    // @PostMapping("/appointments")
    // public String bookAppointment(Appointment appointment, Model model) {
    //     appointmentService.bookAppointment(appointment);
    //     return "redirect:/appointments"; // Redirect to view appointments
    // }
}
