package com.example.insurance_claims.dto;


public class DashboardResponse {

    private long totalIntimation;

    private long totalClaim;

    private long openClaim;

    private long completedClaim;

    private long rejectedClaim;

    public DashboardResponse() {
    }

    public long getTotalIntimation() {
        return totalIntimation;
    }

    public void setTotalIntimation(long totalIntimation) {
        this.totalIntimation = totalIntimation;
    }

    public long getTotalClaim() {
        return totalClaim;
    }

    public void setTotalClaim(long totalClaim) {
        this.totalClaim = totalClaim;
    }

    public long getOpenClaim() {
        return openClaim;
    }

    public void setOpenClaim(long openClaim) {
        this.openClaim = openClaim;
    }

    public long getCompletedClaim() {
        return completedClaim;
    }

    public void setCompletedClaim(long completedClaim) {
        this.completedClaim = completedClaim;
    }

    public long getRejectedClaim() {
        return rejectedClaim;
    }

    public void setRejectedClaim(long rejectedClaim) {
        this.rejectedClaim = rejectedClaim;
    }

}
