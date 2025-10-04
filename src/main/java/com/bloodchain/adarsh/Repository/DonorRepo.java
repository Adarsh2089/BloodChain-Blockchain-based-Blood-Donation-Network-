package com.bloodchain.adarsh.Repository;


import com.bloodchain.adarsh.Model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonorRepo extends JpaRepository<Donor,String> {
}
