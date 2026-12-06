package com.dra.campushub.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "certificate")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer certificateId;
    private Integer registrationId;
    private String certificateNumber;
    private LocalDateTime issuedAt;
    private String certificateURL;
}
