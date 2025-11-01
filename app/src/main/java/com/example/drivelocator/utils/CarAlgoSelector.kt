package com.example.drivelocator.utils

import android.util.Log
import com.example.drivelocator.listener.ICarDataInterface
import com.example.drivelocator.model.CarDataModel


class CarAlgoSelector : ICarDataInterface {
    private val TAG  = CarAlgoSelector::class.simpleName

    override fun carInformation(carDataModel: CarDataModel) {
        Log.i(TAG,"Car model is : ${carDataModel.carModel}")
        Log.i(TAG,"Car latitude is :${carDataModel.latitude}")
        Log.i(TAG,"Car longitude is : ${carDataModel.longitude}")
        algorithmProcessor(carDataModel)
    }

    private val algorithms = mapOf(
        "polestar 2" to Polestar2Algo,
        "polestar 3" to Polestar3Algo,
        "polestar 4" to Polestar4Algo,
        "polestar 5" to Polestar5Algo,
    )

    private fun algorithmProcessor(carDataModel: CarDataModel) {
        val selectedAlgorithm = algorithms[carDataModel.carModel.lowercase()]
        if (selectedAlgorithm == null) {
            Log.i("TAG"," No algorithm found for model: ${carDataModel.carModel}")
            return
        }
        Log.d(TAG, "Running algorithm: ${selectedAlgorithm::class.simpleName}")
        selectedAlgorithm.algorithmResponse(
            carDataModel.latitude,
            carDataModel.longitude
        ) {
            algorithmResponse->
            WaypointsDataStore.saveWaypoints(algorithmResponse)

        }
    }
}