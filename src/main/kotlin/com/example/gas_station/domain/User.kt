package com.example.gas_station.domain

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.time.LocalDate

@Entity
@Table(name = "users", schema = "public")
class User {
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.SEQUENCE)
    @field:Column(name = "id", nullable = false)
    var id: Long? = null

    @field:Column(name = "full_name", nullable = false, length = 400)
    var fullName: String? = null

    @field:Column(name = "birth_date", nullable = false)
    var birthDate: LocalDate? = null

    @field:Column(name = "phone", nullable = false, length = 11)
    var phone: String? = null


    @field:JdbcTypeCode(SqlTypes.JSON)
    @field:Column(name = "social_network_links")
    var socialNetworkLinks: MutableMap<String, Any>? = null

    @field:Column(name = "password", nullable = false, length = 128)
    var password: String? = null

    @field:Column(name = "email", nullable = false, length = 128)
    var email: String? = null
}