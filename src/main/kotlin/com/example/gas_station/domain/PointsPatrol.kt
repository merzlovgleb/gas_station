package com.example.gas_station.domain

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import java.math.BigDecimal
import java.util.*

@Entity
@Table(name = "points_patrol", schema = "public")
class PointsPatrol {
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    @field:Column(name = "id", nullable = false)
    var id: UUID? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "point_id")
    var point: Point? = null

    @field:ManyToOne(fetch = FetchType.LAZY, optional = false)
    @field:JoinColumn(name = "patrol_id", nullable = false)
    var patrol: Patrol? = null

    @field:Column(name = "patrol_price", nullable = false, precision = 10, scale = 2)
    var patrolPrice: BigDecimal? = null

    @field:ColumnDefault("true")
    @field:Column(name = "available_on_point")
    var availableOnPoint: Boolean? = true
}