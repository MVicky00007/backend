package com.dendouser.repository;

import com.dendouser.model.Coupon;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CouponRepository extends MongoRepository<Coupon, String> {

    Optional<Coupon> findByCode(String code);

    List<Coupon> findByIsActiveTrue();

    Optional<Coupon> findByCodeAndIsActiveTrue(String code);
}
