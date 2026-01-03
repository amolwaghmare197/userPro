package com.example.demo.Controller;

import com.example.demo.Component.JwtUtil;
import com.example.demo.Constants.Appconstant;
import com.example.demo.Entity.userDet;
import com.example.demo.Model.*;
import com.example.demo.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@RestController
//@CrossOrigin("*")
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService service;

    @Autowired
    private RestTemplate rt;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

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

        List<userDet> users = List.of(
                new userDet(1L, "Aarav Mehta", "aarav.mehta@example.com", "9876543210", "pass123"),
                new userDet(2L, "Isha Sharma", "isha.sharma@example.com", "9123456780", "pass123"),
                new userDet(3L, "Rohan Verma", "rohan.verma@example.com", "9988776655", "pass123"),
                new userDet(4L, "Sneha Kapoor", "sneha.kapoor@example.com", "9012345678", "pass123"),
                new userDet(5L, "Aditya Singh", "aditya.singh@example.com", "9871234560", "pass123"),
                new userDet(6L, "Neha Joshi", "neha.joshi@example.com", "9765432109", "pass123"),
                new userDet(7L, "Karan Patel", "karan.patel@example.com", "9345678901", "pass123"),
                new userDet(8L, "Priya Nair", "priya.nair@example.com", "9456781230", "pass123"),
                new userDet(9L, "Rahul Das", "rahul.das@example.com", "9234567890", "pass123"),
                new userDet(10L, "Ananya Rao", "ananya.rao@example.com", "9567890123", "pass123"),
                new userDet(11L, "Vikram Jain", "vikram.jain@example.com", "9789012345", "pass123"),
                new userDet(12L, "Meera Kulkarni", "meera.kulkarni@example.com", "9654321098", "pass123"),
                new userDet(13L, "Arjun Reddy", "arjun.reddy@example.com", "9321098765", "pass123"),
                new userDet(14L, "Divya Bhatt", "divya.bhatt@example.com", "9478563210", "pass123"),
                new userDet(15L, "Siddharth Malhotra", "siddharth.m@example.com", "9012783456", "pass123"),
                new userDet(16L, "Kavya Menon", "kavya.menon@example.com", "9876123450", "pass123"),
                new userDet(17L, "Manish Goyal", "manish.goyal@example.com", "9345012789", "pass123"),
                new userDet(18L, "Ritika Sinha", "ritika.sinha@example.com", "9456123780", "pass123"),
                new userDet(19L, "Nikhil Bansal", "nikhil.bansal@example.com", "9234789012", "pass123"),
                new userDet(20L, "Tanya Desai", "tanya.desai@example.com", "9561237890", "pass123"),
                new userDet(21L, "Harsh Vardhan", "harsh.v@example.com", "9783456120", "pass123"),
                new userDet(22L, "Pooja Agarwal", "pooja.agarwal@example.com", "9650123789", "pass123"),
                new userDet(23L, "Yash Thakur", "yash.thakur@example.com", "9327890123", "pass123"),
                new userDet(24L, "Simran Kaur", "simran.kaur@example.com", "9471234567", "pass123"),
                new userDet(25L, "Amit Chauhan", "amit.chauhan@example.com", "9012347890", "pass123"),
                new userDet(26L, "Rhea D'Souza", "rhea.dsouza@example.com", "9876540123", "pass123"),
                new userDet(27L, "Varun Mishra", "varun.mishra@example.com", "9345671234", "pass123"),
                new userDet(28L, "Naina Gupta", "naina.gupta@example.com", "9456789012", "pass123"),
                new userDet(29L, "Abhishek Roy", "abhishek.roy@example.com", "9234560123", "pass123"),
                new userDet(30L, "Shruti Saxena", "shruti.saxena@example.com", "9567893456", "pass123")
        );

        for(userDet u: users){
            service.save(u);
        }
        //return service.save(user);
        return null;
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
                String hotelUrl = Appconstant.HOTELURL + "/getById/" + r.getHotelId();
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

    @PostMapping("/reg")
    public ResponseEntity<?> reg(@RequestBody RegisterRequest rg){
        try {
            service.registerUser(rg);
            return ResponseEntity.ok("User registered successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<userDet> userOpt = service.getByEmail(request.getEmail());

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }

        userDet user = userOpt.get();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return ResponseEntity.ok(new LoginResponse(token, "Login successful"));
    }



}


