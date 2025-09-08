package com.eventos.tec.api.domin.repositories;

import com.eventos.tec.api.domin.coupom.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CouponReposutory extends JpaRepository<Coupon, UUID> {
}
