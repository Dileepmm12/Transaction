package com.poc.Transaction.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionDTO {

    private Long transactionsId;

    @NotBlank(message = "Transaction type is required")
    private String transactionsType;

    @NotBlank(message = "Current status is required")
    private String curStat;

    @NotBlank(message = "Original status is required")
    private String origStat;

    @NotBlank(message = "Reference ID is required")
    private String refId;
}
