package com.example.reviewservice.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;
@EntityListeners(AuditingEntityListener.class) // ✅ Required for auditing
@SuperBuilder
@NoArgsConstructor(force = true)
@AllArgsConstructor
@MappedSuperclass  // ✅ Base class for entities
public abstract class BASEMODEL {
@Getter
@Setter


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
    String content;
    protected  double rating;

    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP)// this annotation tells about the format of date object is to be stored
    @CreatedDate//tells spring that only handle it for obj creation
    protected Date Createdat;



    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP)// this annotation teels about the format of date object is to be stored
    @LastModifiedDate//tells spring that only handle it for obj update
    protected Date updatedat;



}
