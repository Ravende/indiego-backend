package com.ravende.indiego.domain.performance.application;

import com.ravende.indiego.domain.band.Band;
import com.ravende.indiego.domain.performance.Performance;
import com.ravende.indiego.global.entity.BaseTimeEntity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "band_applications", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"performance_id", "band_id"})
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class BandApplication extends BaseTimeEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "performance_id", nullable = false)
    private Performance performance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "band_id", nullable = false)
    private Band band;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private BandApplicationStatus status;

    private String setlist;

    private String message;
}