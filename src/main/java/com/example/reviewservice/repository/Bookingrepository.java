package com.example.reviewservice.repository;

import com.example.reviewservice.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.reviewservice.models.Review;
import org.springframework.stereotype.Repository;

@Repository
public interface Bookingrepository extends JpaRepository<Booking,Long> {


}
