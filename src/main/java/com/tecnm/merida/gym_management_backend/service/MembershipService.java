package com.tecnm.merida.gym_management_backend.service;

import com.tecnm.merida.gym_management_backend.entity.Membership;
import com.tecnm.merida.gym_management_backend.entity.MembershipItem;
import com.tecnm.merida.gym_management_backend.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MembershipService {

    @Autowired
    private MembershipRepository membershipRepository;

    public List<Membership> getAll() {
        return (List<Membership>) membershipRepository.findAll();
    }

    public Optional<List<Membership>> getByMember(Integer memberId) {
        return membershipRepository.findByMemberId(memberId)
                .filter(memberships -> !memberships.isEmpty());
    }

    @Transactional
    public Membership save(Membership membership) {
        validate(membership);
        membership.setId(null);
        if (membership.getStatus() == null || membership.getStatus().isBlank()) {
            membership.setStatus("ACTIVE");
        }
        return membershipRepository.save(membership);
    }

    private void validate(Membership membership) {
        if (membership.getMemberId() == null) {
            throw new IllegalArgumentException("memberId is required");
        }
        if (membership.getStartDate() == null || membership.getEndDate() == null) {
            throw new IllegalArgumentException("startDate and endDate are required");
        }
        if (membership.getEndDate().isBefore(membership.getStartDate())) {
            throw new IllegalArgumentException("endDate cannot be before startDate");
        }
        if (membership.getPaymentMethod() == null || membership.getPaymentMethod().isBlank()) {
            throw new IllegalArgumentException("paymentMethod is required");
        }
        if (membership.getItems() == null || membership.getItems().isEmpty()) {
            throw new IllegalArgumentException("A membership requires at least one item");
        }

        for (MembershipItem item : membership.getItems()) {
            if (item.getPlanId() == null) {
                throw new IllegalArgumentException("Each item requires a planId");
            }
            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Each item requires a quantity greater than zero");
            }
            if (item.getTotal() == null || item.getTotal() < 0) {
                throw new IllegalArgumentException("Each item requires a total of zero or greater");
            }
            item.setId(null);
            if (item.getActive() == null) {
                item.setActive(true);
            }
        }
    }
}