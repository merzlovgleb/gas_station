package com.example.gas_station.presentation.menu

import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class MenuPrinter(
    @field:PersistenceContext
    private val entityManager: EntityManager,
) : CommandLineRunner {

    override fun run(vararg args: String?) {

    }
}