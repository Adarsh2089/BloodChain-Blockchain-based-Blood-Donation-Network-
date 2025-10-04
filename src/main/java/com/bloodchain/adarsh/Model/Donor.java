package com.bloodchain.adarsh.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Donor {

    @Id
    private String donorId;
    private String name;
    private int age;
    private String bloodType;
    private String contactNumber;
    private String address;
}
