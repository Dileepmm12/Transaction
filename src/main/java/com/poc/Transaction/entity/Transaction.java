package com.poc.Transaction.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionsId;

    @Column(nullable = false)
    private String transactionsType;

    @Column(nullable = false)
    private String curStat;

    @Column(nullable = false)
    private String origStat;

    @Column(nullable = false)
    private String refId;
}
