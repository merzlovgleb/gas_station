package com.example.gas_station.domain

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "patrol", schema = "public")
class Patrol {
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.SEQUENCE)
    @field:Column(name = "id", nullable = false)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "owner_id")
    var owner: User? = null

    @field:ColumnDefault("now()")
    @field:Column(name = "created_at")
    var createdAt: LocalDateTime? = null

    @ColumnDefault("now()")
    @Column(name = "updated_at")
    var updatedAt: LocalDateTime? = null

    @Column(name = "cost", nullable = false, precision = 10, scale = 2)
    var cost: BigDecimal? = null
    @field:Enumerated(EnumType.STRING)
    var status: PatrolStatus? = PatrolStatus.CREATED
    enum class PatrolStatus {
        CREATED,
        IN_WORK,
        REFILLED,
        CANCELLED_BY_POINT,
        CANCELLED_BY_CLIENT
    }
}