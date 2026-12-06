package com.dra.campushub.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "event")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer eventId;
    private String title;
    @Column(columnDefinition = "TEXT")
    private String description;
    private String organizer;
    private Integer categoryId;
    private LocalDate eventDate;
    private LocalTime startTime;
    private String location;
    private Integer capacity;
}