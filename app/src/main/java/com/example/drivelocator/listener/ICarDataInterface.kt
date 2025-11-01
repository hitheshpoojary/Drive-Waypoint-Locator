package com.example.drivelocator.listener

import com.example.drivelocator.model.CarDataModel

interface ICarDataInterface {
    fun carInformation(carDataModel: CarDataModel)
}