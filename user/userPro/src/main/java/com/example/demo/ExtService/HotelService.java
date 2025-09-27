package com.example.demo.ExtService;
import org.springframework.cloud.openfeign.FeignClient;
import java.util.List;
import com.example.demo.Model.Hotel;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "hotel")
public interface HotelService {

    @GetMapping("/hotels/")
    List<Hotel> getAllHotels();

}
