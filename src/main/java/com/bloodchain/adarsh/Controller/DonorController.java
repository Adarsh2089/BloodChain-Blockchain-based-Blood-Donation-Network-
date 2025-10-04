package com.bloodchain.adarsh.Controller;


import com.bloodchain.adarsh.Model.Donor;
import com.bloodchain.adarsh.Service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/donor")
@CrossOrigin("*")
public class DonorController {

    @Autowired
    DonorService donorService;

    @PostMapping("/register")
    public Donor registerDonor(@RequestBody Donor donor) {
        return donorService.saveDonor(donor);
    }

    @GetMapping("/test")
    public String test (){
        return "Sab Changa hai";
    }
}
