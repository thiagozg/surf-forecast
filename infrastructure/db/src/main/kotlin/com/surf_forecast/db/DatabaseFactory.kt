package com.surf_forecast.db

import com.surf_forecast.db.table.ForecastConditionsTable
import com.surf_forecast.db.table.ForecastPeriodsTable
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

/*
 * Created by Thiago Zagui Giacomini on 01/03/2026.
 * See thiagozg on GitHub: https://github.com/thiagozg
 */
object DatabaseFactory {
    fun init() {
        Database.connect(
            url = "jdbc:postgresql://localhost:5432/forecast",
            driver = "org.postgresql.Driver",
            user = "surf",
            password = "surf"
        )

        transaction {
            SchemaUtils.createMissingTablesAndColumns(
                ForecastConditionsTable,
                ForecastPeriodsTable
            )
        }
    }
}
