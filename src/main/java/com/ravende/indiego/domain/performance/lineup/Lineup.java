package com.ravende.indiego.domain.performance.lineup;

import com.ravende.indiego.global.entity.BaseTimeEntity;
import com.ravende.indiego.domain.performance.Performance;
import com.ravende.indiego.domain.band.Band;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lineups", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"performance_id", "band_id"}),
    @UniqueConstraint(columnNames = {"performance_id", "lineup_order"})
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class Lineup extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "performance_id", nullable = false)
    private Performance performance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "band_id", nullable = false)
    private Band band;

    @Column(name = "lineup_order", nullable = false)
    private Integer lineupOrder;

}