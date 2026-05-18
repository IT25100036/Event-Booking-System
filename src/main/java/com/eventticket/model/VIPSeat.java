package com.eventticket.model;

public class VIPSeat extends Seat {
    private String vipBenefits;

    public VIPSeat() {
        super();
        this.seatType = "VIP";
    }

    public VIPSeat(String seatID, String eventID, String sessionDate, String sessionTime, String seatNumber, double price, boolean isAvailable, String vipBenefits) {
        super(seatID, eventID, sessionDate, sessionTime, seatNumber, "VIP", price, isAvailable);
        this.vipBenefits = vipBenefits;
    }

    public double calculateVIPPrice() {
        return this.price * 1.5;
    }

    public void viewBenefits() {
    }

    public String getVipBenefits() {
        return vipBenefits;
    }

    public void setVipBenefits(String vipBenefits) {
        this.vipBenefits = vipBenefits;
    }
}

