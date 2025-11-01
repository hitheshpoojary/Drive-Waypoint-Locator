package com.example.drivelocator.utils

import com.example.drivelocator.model.WaypointsAroundMeModel

object WaypointsDataStore {
    private val sessionHistoricalData = mutableListOf<WaypointsAroundMeModel>()

    fun saveWaypoints(waypointsList: List<WaypointsAroundMeModel>){
        sessionHistoricalData.addAll(waypointsList)
    }

    fun getHistoricalWaypointsData(): List<WaypointsAroundMeModel> = sessionHistoricalData.toList()

    fun clearWaypoints() = sessionHistoricalData.clear()
}