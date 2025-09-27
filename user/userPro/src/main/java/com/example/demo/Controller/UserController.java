package com.example.demo.Controller;

import com.example.demo.Constants.Appconstant;
import com.example.demo.Entity.userDet;
import com.example.demo.Model.Hotel;
import com.example.demo.Model.Rating;
import com.example.demo.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService service;

    @Autowired
    private RestTemplate rt;

    @GetMapping
    public List<userDet> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public userDet getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public userDet create(@RequestBody userDet user) {
        return service.save(user);
    }

    @GetMapping("/getAllHotels")
    public ResponseEntity getAllHotels(){
        System.out.println("hit");
        List forObject = rt.getForObject("http://hotel/hotels/", List.class);
        //List<Hotel> allHotels = response.getBody();
        return ResponseEntity.ok(forObject);
    }

    //design a api so based on id , which hotels he give ratings
    @GetMapping("/getAllHotelsAlongWithRating/{id}")
    public ResponseEntity getReviewHotels(@PathVariable int id){
        System.out.println("hit");

        //
        //String url = Appconstant.RARINGURL+"user/"+ id;
        String url = "http://rating/reviews/user/"+id;
//        System.out.println(url);
//        List<Rating> getAllRatingFromUser = rt.getForObject(url, List.class);
//        System.out.println(getAllRatingFromUser);

        ResponseEntity<List<Rating>> response = rt.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Rating>>() {}
        );
        List<Rating> getAllRatingFromUser = response.getBody();

        if(getAllRatingFromUser != null) {
            for (Rating r : getAllRatingFromUser) {
                String hotelUrl = Appconstant.HOTELURL + "/" + r.getHotelId();
                Hotel hotel = rt.getForObject(hotelUrl, Hotel.class);
                r.setHotel(hotel);
                System.out.println(hotel);
            }
        }

        //List forObject = rt.getForObject(Appconstant.HOTELURL, List.class);
        //List<Hotel> allHotels = response.getBody();
        return ResponseEntity.ok(getAllRatingFromUser);
    }

    @GetMapping("/getAllHotelViaFiegn")
    public List<Hotel> getAllHotelTestFie(){
        return service.getAllHotelByFeign();
    }
}
