package com.example.gas_station.domain

import jakarta.persistence.*
import java.util.UUID

@Entity
@Table(name = "adresses")
data class Address(
@field:Id
@field:GeneratedValue(
    strategy = GenerationType.UUID
)
    val id: UUID,
    @field:Column(name = "value")
    val value: String
)
