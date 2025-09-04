package com.example.reviewservice.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter@Setter
@Entity
@Table(name = "passenger_rev")

public class Passengerreview extends Review{


   @Column(nullable = false)
  private String passcontent;

 @Column(nullable = false)
  private String passrating;

}
