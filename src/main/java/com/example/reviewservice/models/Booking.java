package com.example.reviewservice.models;
import java.time.LocalTime;
import jakarta.persistence.*;
import jdk.jfr.Timestamp;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.type.Type;
import org.springframework.data.annotation.CreatedDate;

import java.sql.Date;
import java.sql.Time;
@SuperBuilder

@Entity
@Getter
@Setter
@NoArgsConstructor

public class Booking  extends BASEMODEL{
        @OneToOne(cascade = CascadeType.REMOVE)// persistxs mean all dependent obj created first then  while remove mean if b idesleting then dependent obj also delete
        @JoinColumn(name = "review_id")

        private Review review;//defined 1 to 1 realtioship between review and booking



    private LocalTime myDateTime;

    private  String content;



    private LocalTime endtime;


    @Enumerated(value = EnumType.STRING)//to give type bydefault it int
    private Bokkingstatus status;



}
