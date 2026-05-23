package service;

import repository.PricingRuleRepository;

import java.time.LocalDateTime;

public class PricingRuleService {
    PricingRuleRepository pricingRuleRepository;

    public PricingRuleService(PricingRuleRepository pricingRuleRepository) {
        this.pricingRuleRepository=pricingRuleRepository;
    }

    public double getPrice(LocalDateTime entryTime,LocalDateTime exitTime) {
        return pricingRuleRepository.getTotalPrice(entryTime,exitTime);
    }
}
