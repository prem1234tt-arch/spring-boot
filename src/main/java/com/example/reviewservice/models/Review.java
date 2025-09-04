package com.example.reviewservice.models;
import lombok.experimental.SuperBuilder;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor(force = true)
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
@SuperBuilder
@Table(name = "booking_rev")//into db
@Entity         //here for java logic name
public class Review extends BASEMODEL{




    String content;

    private  double rating;



 @Override
    public String toString(){
      return "review"+"   "+this.content+" "+this.Createdat;
    }
}
