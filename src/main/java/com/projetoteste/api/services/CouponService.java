package com.projetoteste.api.services;

import com.projetoteste.api.domain.coupon.Coupon;
import com.projetoteste.api.domain.coupon.CouponRequestDTO;
import com.projetoteste.api.domain.event.Event;
import com.projetoteste.api.repositories.CouponRepository;
import com.projetoteste.api.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class CouponService {

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private EventRepository eventRepository;

    public Coupon createCoupon(UUID eventId, CouponRequestDTO data) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));

        Coupon newCoupon = new Coupon();

        newCoupon.setCode(data.code());
        newCoupon.setDiscount(data.discount());
        newCoupon.setValid(new Date(data.valid()));
        newCoupon.setEvent(event);

        return couponRepository.save(newCoupon);
    }
}
