package com.example.nayepankh;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.nayepankh.model.Campaign;
import com.example.nayepankh.model.CampaignCategory;
import com.example.nayepankh.repo.CampaignRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class NayePankhSupportHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(NayePankhSupportHubApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(CampaignRepository campaignRepository) {
        return args -> {
            if (campaignRepository.count() == 0) {
                campaignRepository.save(new Campaign(null, "School Kit Drive", CampaignCategory.EDUCATION,
                        new BigDecimal("50000"), new BigDecimal("18500"),
                        LocalDate.now().minusDays(18), "ACTIVE",
                        "Collect school bags, notebooks, and stationery for underprivileged children."));

                campaignRepository.save(new Campaign(null, "Hygiene Awareness Camp", CampaignCategory.HYGIENE,
                        new BigDecimal("25000"), new BigDecimal("9400"),
                        LocalDate.now().minusDays(10), "ACTIVE",
                        "Distribute sanitary napkins and conduct hygiene awareness sessions."));

                campaignRepository.save(new Campaign(null, "Winter Clothes Drive", CampaignCategory.CLOTHES,
                        new BigDecimal("40000"), new BigDecimal("24000"),
                        LocalDate.now().minusDays(30), "PLANNED",
                        "Gather blankets, warm clothes, and shoes for families in need."));

                campaignRepository.save(new Campaign(null, "Community Meal Drive", CampaignCategory.FOOD,
                        new BigDecimal("60000"), new BigDecimal("41250"),
                        LocalDate.now().minusDays(7), "ACTIVE",
                        "Provide nutritious meals to people in underserved areas."));
            }
        };
    }
}
