package com.example.gas_station.domain

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

@Entity
@Table(name = "gas_station", schema = "public")
class GasStation {
    @field:Id
    @field:SequenceGenerator(
        name = "gas_station_ids_seq_gen",
        sequenceName = "gas_station_id_seq",
        initialValue = 0,

    )
    @field:GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gas_station_ids_seq")
    @field:Column(name = "id", nullable = false)
    var id: Long? = null

    @field:Column(name = "title", nullable = false, length = 100)
    var title: String? = null

    @field:JdbcTypeCode(SqlTypes.JSON)
    @field:Column(name = "metadata", nullable = false)
    var metadata: MutableMap<String, Any>? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "address_id")
    var address: Address? = null
}