package dev.bank.openbank.database.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerEntity {

    //Customer Data
    private Integer id;
    private Character role;
    private boolean active;

    //Relationships
    private String agencyId;
    private String accountId;

    //Personal
    private BigDecimal balance;
    private String name;
    private String lastName;
    private String cpf;
    private String rg;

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
    private String cellphone;
    private String email;

    //Dates
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updatedAt;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime lastLogin;

}

