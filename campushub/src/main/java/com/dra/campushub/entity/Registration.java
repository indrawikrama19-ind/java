package com.dra.campushub.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "registration")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer registrationId;
    private Integer userId;
    private Integer eventId;
    private LocalDate registrationDate;
    private String status;
    private String attendanceStatus;
    private Integer ticketId;
    private String ticketCode;
    private LocalDateTime issuedAt;
}