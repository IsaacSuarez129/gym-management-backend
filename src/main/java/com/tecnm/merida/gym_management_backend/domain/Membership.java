package com.tecnm.merida.gym_management_backend.domain;

import java.time.LocalDateTime;
import java.util.List;

public class Membership {

    private Integer membershipId;
    private Integer memberId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String paymentMethod;
    private String notes;
    private String status;
    private List<MembershipItem> items;

    public Integer getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(Integer membershipId) {
        this.membershipId = membershipId;
    }

    public Integer getMemberId() {
        return memberId;
    }

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<MembershipItem> getItems() {
        return items;
    }

    public void setItems(List<MembershipItem> items) {
        this.items = items;
    }
}