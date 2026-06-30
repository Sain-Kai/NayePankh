package com.example.nayepankh.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Enumerated(EnumType.STRING)
    private CampaignCategory category;

    private BigDecimal targetAmount;
    private BigDecimal raisedAmount;
    private LocalDate startDate;
    private String status;

    @Column(length = 1000)
    private String description;

    public Campaign() {}

    public Campaign(Long id, String title, CampaignCategory category, BigDecimal targetAmount, BigDecimal raisedAmount,
                    LocalDate startDate, String status, String description) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.targetAmount = targetAmount;
        this.raisedAmount = raisedAmount;
        this.startDate = startDate;
        this.status = status;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public CampaignCategory getCategory() { return category; }
    public BigDecimal getTargetAmount() { return targetAmount; }
    public BigDecimal getRaisedAmount() { return raisedAmount; }
    public LocalDate getStartDate() { return startDate; }
    public String getStatus() { return status; }
    public String getDescription() { return description; }
}
