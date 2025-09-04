package com.example.reviewservice.repository;

import com.example.reviewservice.models.Review;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Reviewrepository extends JpaRepository<Review,Long> {



}


