package com.metered.kotlinpractice.ui.Bank.model

data class BankDetails (
    val data : Detail?=null,
    val name : String?=null,
    val eightd_has_key_dispenser : Boolean,
    val station_type : String?=null
)

data class Detail(
    val stations : ArrayList<Stations>
)

data class Stations(
    val electric_bike_surcharge_waiver : Boolean,
    val rental_methods : ArrayList<String>,
    val lon: Double,
    val lat: Double,
    val short_name : String,
    val capacity : Int,
    val region_id : String,
    val has_kiosk : Boolean,
    val station_id : String,
    val name : String,
)
