package com.example.nayepankh.repo;

import com.example.nayepankh.model.CampaignCategory;
import com.example.nayepankh.model.Donation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonationRepository extends JpaRepository<Donation, Long> {
    List<Donation> findByDonorNameContainingIgnoreCaseOrCampaignNameContainingIgnoreCaseOrPaymentModeContainingIgnoreCase(
            String donorName, String campaignName, String paymentMode);

    List<Donation> findByCategory(CampaignCategory category);
}
