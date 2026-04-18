package dev.bank.openbank.database.model;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class TransactionEntity {

    //Transaction Data
    private int id;
    private String customerOriginId;
    private String customerDestinationId;
    private BigDecimal amount;

    //Dates
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime processedAt;

}
