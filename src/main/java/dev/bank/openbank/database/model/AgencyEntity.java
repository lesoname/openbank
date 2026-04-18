package dev.bank.openbank.database.model;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class AgencyEntity {

    //Agency Data
    private int id;
    private String name;
    private String code;
    private String digit;

    //Address
    private String country;
    private String state;
    private String city;
    private String district;
    private String address;
    private String residenceNumber;
    private String cep;

    //Contact
    private String phone;
    private String email;

    //Dates
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}


