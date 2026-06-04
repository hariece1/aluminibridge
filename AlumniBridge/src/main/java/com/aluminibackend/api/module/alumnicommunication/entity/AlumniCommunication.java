package com.aluminibackend.api.module.alumnicommunication.entity;

import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationStatus;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alumni_communications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlumniCommunication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commId;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CommunicationType type;

    private String targetSegment;

    private LocalDateTime sentDate;

    private Double openRate;

    private Double clickRate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CommunicationStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (openRate == null) {
            openRate = 0.0;
        }

        if (clickRate == null) {
            clickRate = 0.0;
        }

        if (status == null) {
            status = CommunicationStatus.DRAFT;
        }
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}