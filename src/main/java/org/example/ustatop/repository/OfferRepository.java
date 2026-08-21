package org.example.ustatop.repository;

import org.example.ustatop.entity.Offer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OfferRepository extends JpaRepository<Offer, UUID> {
    List<Offer> findByOrderId(UUID orderId);
    List<Offer> findByMasterId(UUID masterId);
}
