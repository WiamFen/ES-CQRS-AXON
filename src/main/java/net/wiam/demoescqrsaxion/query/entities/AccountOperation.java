package net.wiam.demoescqrsaxion.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.wiam.demoescqrsaxion.enums.OperationType;

import java.time.Instant;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class AccountOperation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Instant date;
    private double amount;
    @Enumerated(EnumType.STRING)
    private OperationType type;
    private String currency;
    @ManyToOne
    private Account account;
}
