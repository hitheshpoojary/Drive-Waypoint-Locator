package com.example.drivelocator.utils

import android.util.Log
import com.example.drivelocator.listener.IWaypointsInterface
import com.example.drivelocator.model.WaypointsAroundMeModel

object Polestar5Algo  : IWaypointsInterface{
    private val TAG = Polestar5Algo::class.simpleName

    override fun algorithmResponse(
        carLatitude: Double,
        carLongitude: Double,
        onDataReady: (List<WaypointsAroundMeModel>) -> Unit
    ) {
        //TODO : Polestar 5 algorithm will be written here
        Log.i(TAG, "Running Polestar 5 algorithm for location ($carLatitude, $carLongitude)")
        // after processing the algo , assuming the data will be received in json format
        val cloudResponse: List<WaypointsAroundMeModel> = getWaypoints()
        onDataReady(cloudResponse)
    }
    private fun getWaypoints(): List<WaypointsAroundMeModel> {
        return emptyList()
    }


}