package com.dendouser.repository;

import com.dendouser.model.OtpRecord;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpRepository extends MongoRepository<OtpRecord, String> {

    Optional<OtpRecord> findByPhoneAndVerifiedFalse(String phone);

    void deleteByPhone(String phone);
}
