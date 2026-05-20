package com.projetoteste.api.controllers;


import com.projetoteste.api.domain.coupon.Coupon;
import com.projetoteste.api.domain.coupon.CouponRequestDTO;
import com.projetoteste.api.services.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/coupon")
public class CouponController {

    @Autowired
    private CouponService couponService;

    @PostMapping("/event/{eventId}")
    public ResponseEntity<Coupon> create(@PathVariable UUID eventId, CouponRequestDTO body) {
        Coupon newCoupon = this.couponService.createCoupon(eventId, body);
        return ResponseEntity.ok(newCoupon);
    }
}
