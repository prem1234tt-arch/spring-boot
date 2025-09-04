package com.example.reviewservice.services;
import com.example.reviewservice.models.Review;
import com.example.reviewservice.models.Booking;
import com.example.reviewservice.models.Review;
import com.example.reviewservice.repository.Bookingrepository;
import com.example.reviewservice.repository.Reviewrepository;
import lombok.Builder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.expression.spel.ast.OpAnd;
import org.springframework.stereotype.Service;

import java.sql.Time;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;
// generates constructor for final fields

@Service
public class ReviewService implements CommandLineRunner {
    private final Reviewrepository reviewrepository;
    private final Bookingrepository bookingrepo;

    public ReviewService(Reviewrepository reviewrepository, Bookingrepository bookingrepo) {
        this.reviewrepository = reviewrepository;
        this.bookingrepo = bookingrepo;
    }
   @Override
  public void run(String...args) throws Exception{
       System.out.println("*********");
       Review r=Review.builder()
               .content("ride nice")
               .rating(5.0)

               .build();//for plain ibject

       Booking b=Booking.builder()
               .content("prem")
               .rating(5.0)
               .review(r)
               .endtime(LocalTime.now())



               .myDateTime(LocalTime.now())

               .build();

       bookingrepo.save(b);
       List<Review> review =reviewrepository.findAll();
       for(Review reviews:review){
          System.out.println(reviews.getContent());


     }

//       Optional<Booking> b=bookingrepo.findById(2l);
//       if(b.isPresent())
//       {
//           bookingrepo.delete(b.get());
//       }
   }





}
