package com.example.nayepankh.service;

import com.example.nayepankh.model.CampaignCategory;
import com.example.nayepankh.model.Donation;
import com.example.nayepankh.model.Volunteer;
import com.example.nayepankh.repo.CampaignRepository;
import com.example.nayepankh.repo.DonationRepository;
import com.example.nayepankh.repo.VolunteerRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final DonationRepository donationRepository;
    private final VolunteerRepository volunteerRepository;
    private final CampaignRepository campaignRepository;

    public DashboardService(DonationRepository donationRepository, VolunteerRepository volunteerRepository, CampaignRepository campaignRepository) {
        this.donationRepository = donationRepository;
        this.volunteerRepository = volunteerRepository;
        this.campaignRepository = campaignRepository;
    }

    public Map<String, Object> dashboardStats() {
        List<Donation> donations = donationRepository.findAll();
        List<Volunteer> volunteers = volunteerRepository.findAll();

        BigDecimal totalDonations = donations.stream()
                .map(Donation::getAmount)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long activeVolunteers = volunteers.stream().filter(Volunteer::isActive).count();

        Map<String, Long> donationsByCategory = donations.stream()
                .filter(d -> d.getCategory() != null)
                .collect(Collectors.groupingBy(d -> d.getCategory().name(), LinkedHashMap::new, Collectors.counting()));

        Map<String, BigDecimal> amountByCategory = donations.stream()
                .filter(d -> d.getCategory() != null && d.getAmount() != null)
                .collect(Collectors.groupingBy(d -> d.getCategory().name(), LinkedHashMap::new,
                        Collectors.reducing(BigDecimal.ZERO, Donation::getAmount, BigDecimal::add)));

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("donationCount", donations.size());
        data.put("totalDonations", totalDonations);
        data.put("volunteerCount", volunteers.size());
        data.put("activeVolunteerCount", activeVolunteers);
        data.put("campaignCount", campaignRepository.count());
        data.put("donationsByCategory", donationsByCategory);
        data.put("amountByCategory", amountByCategory);
        return data;
    }

    public Map<String, Long> donationsByMonth() {
        return donationRepository.findAll().stream()
                .filter(d -> d.getDonationDate() != null)
                .collect(Collectors.groupingBy(d -> d.getDonationDate().getMonth().name(), LinkedHashMap::new, Collectors.counting()));
    }

    public Map<String, BigDecimal> amountByCampaign() {
        return donationRepository.findAll().stream()
                .filter(d -> d.getCampaignName() != null && d.getAmount() != null)
                .collect(Collectors.groupingBy(Donation::getCampaignName, LinkedHashMap::new,
                        Collectors.reducing(BigDecimal.ZERO, Donation::getAmount, BigDecimal::add)));
    }

    public Map<String, Long> volunteersByCity() {
        return volunteerRepository.findAll().stream()
                .filter(v -> v.getCity() != null)
                .collect(Collectors.groupingBy(Volunteer::getCity, LinkedHashMap::new, Collectors.counting()));
    }
}
