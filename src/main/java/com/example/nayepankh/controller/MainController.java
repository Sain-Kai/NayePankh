package com.example.nayepankh.controller;

import com.example.nayepankh.model.CampaignCategory;
import com.example.nayepankh.model.Donation;
import com.example.nayepankh.model.Volunteer;
import com.example.nayepankh.repo.CampaignRepository;
import com.example.nayepankh.repo.DonationRepository;
import com.example.nayepankh.repo.VolunteerRepository;
import com.example.nayepankh.service.DashboardService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class MainController {

    private final DonationRepository donationRepository;
    private final VolunteerRepository volunteerRepository;
    private final CampaignRepository campaignRepository;
    private final DashboardService dashboardService;

    public MainController(DonationRepository donationRepository, VolunteerRepository volunteerRepository,
                          CampaignRepository campaignRepository, DashboardService dashboardService) {
        this.donationRepository = donationRepository;
        this.volunteerRepository = volunteerRepository;
        this.campaignRepository = campaignRepository;
        this.dashboardService = dashboardService;
    }

    private void addHomeAttributes(Model model) {
        model.addAllAttributes(dashboardService.dashboardStats());
        model.addAttribute("campaigns", campaignRepository.findAll());
        model.addAttribute("latestDonations", donationRepository.findAll().stream().limit(5).toList());
        model.addAttribute("latestVolunteers", volunteerRepository.findAll().stream().limit(5).toList());
        model.addAttribute("categories", CampaignCategory.values());
        model.addAttribute("newDonation", new Donation());
        model.addAttribute("newVolunteer", new Volunteer());
    }

    @GetMapping("/")
    public String home(Model model) {
        addHomeAttributes(model);
        return "index";
    }

    @PostMapping("/donations")
    public String saveDonation(@Valid @ModelAttribute("newDonation") Donation donation, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            addHomeAttributes(model);
            model.addAttribute("newDonation", donation);
            return "index";
        }
        donationRepository.save(donation);
        return "redirect:/donations";
    }

    @GetMapping("/donations")
    public String donations(Model model) {
        model.addAttribute("donations", donationRepository.findAll());
        model.addAttribute("categories", CampaignCategory.values());
        model.addAttribute("newDonation", new Donation());
        return "donations";
    }

    @PostMapping("/volunteers")
    public String saveVolunteer(@Valid @ModelAttribute("newVolunteer") Volunteer volunteer, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            addHomeAttributes(model);
            model.addAttribute("newVolunteer", volunteer);
            return "index";
        }
        volunteerRepository.save(volunteer);
        return "redirect:/volunteers";
    }

    @GetMapping("/volunteers")
    public String volunteers(Model model) {
        model.addAttribute("volunteers", volunteerRepository.findAll());
        model.addAttribute("newVolunteer", new Volunteer());
        return "volunteers";
    }

    @GetMapping("/campaigns")
    public String campaigns(Model model) {
        model.addAttribute("campaigns", campaignRepository.findAll());
        return "campaigns";
    }

    @GetMapping("/search")
    public String search(@RequestParam(name = "q", required = false, defaultValue = "") String q, Model model) {
        List<Donation> donationResults = new ArrayList<>();
        List<Volunteer> volunteerResults = new ArrayList<>();

        if (!q.isBlank()) {
            donationResults = donationRepository
                    .findByDonorNameContainingIgnoreCaseOrCampaignNameContainingIgnoreCaseOrPaymentModeContainingIgnoreCase(q, q, q);
            volunteerResults = volunteerRepository
                    .findByFullNameContainingIgnoreCaseOrCityContainingIgnoreCaseOrSkillAreaContainingIgnoreCase(q, q, q);
        }

        model.addAttribute("query", q);
        model.addAttribute("donationResults", donationResults);
        model.addAttribute("volunteerResults", volunteerResults);
        return "search";
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("stats", dashboardService.dashboardStats());
        model.addAttribute("donationsByMonth", dashboardService.donationsByMonth());
        model.addAttribute("amountByCampaign", dashboardService.amountByCampaign());
        model.addAttribute("volunteersByCity", dashboardService.volunteersByCity());
        return "reports";
    }

    @PostMapping("/donations/{id}/delete")
    public String deleteDonation(@PathVariable Long id) {
        donationRepository.deleteById(id);
        return "redirect:/donations";
    }

    @PostMapping("/volunteers/{id}/delete")
    public String deleteVolunteer(@PathVariable Long id) {
        volunteerRepository.deleteById(id);
        return "redirect:/volunteers";
    }
}
