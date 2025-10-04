package com.bloodchain.adarsh.Service;

import com.bloodchain.adarsh.Model.Donor;
import com.bloodchain.adarsh.Repository.DonorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DonorService {

    @Autowired
    DonorRepo donorRepo;

    public Donor saveDonor(Donor donor) {
        return donorRepo.save(donor);
    }
}
