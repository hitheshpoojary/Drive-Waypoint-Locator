package com.example.drivelocator.listener

import com.example.drivelocator.model.WaypointsAroundMeModel

interface IWaypointsInterface {
    fun algorithmResponse(
        carLatitude: Double,
        carLongitude: Double,
        onDataReady: (List<WaypointsAroundMeModel>) -> Unit)
}