package com.ravende.indiego.domain.performance;

import java.time.LocalDateTime;

import com.ravende.indiego.domain.user.User;
import com.ravende.indiego.domain.venue.Venue;
import com.ravende.indiego.global.entity.BaseTimeEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "performances")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class Performance extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venue_id", nullable = false)
    private Venue venue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizer_id", nullable = false)
    private User organizer;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private PerformanceStatus status;

    @Column(name = "performance_date", nullable = false)
    private LocalDateTime performanceDate;

    @Column(name = "max_bands")
    private Integer maxBands;

    @Column(name = "apply_deadline")
    private LocalDateTime applyDeadline;

    @Column(name = "ticket_price", nullable = false)
    private Integer ticketPrice;

    @Column(nullable = false)
    private Integer capacity;

    @Column(name = "remaining_tickets", nullable = false)
    private Integer remainingTickets;

    @Column(name = "booking_open_at")
    private LocalDateTime bookingOpenAt;
}
