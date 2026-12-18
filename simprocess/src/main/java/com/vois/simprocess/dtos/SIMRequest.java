package com.vois.simprocess.dtos;

public record SIMRequest(String adharNumber, String customerName,
                         String simNumber, String activationPlan,
                         String mobileNo, boolean kycVerified) {
}
