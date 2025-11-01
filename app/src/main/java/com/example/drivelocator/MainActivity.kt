package com.example.drivelocator

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.drivelocator.databinding.ActivityMainBinding
import com.example.drivelocator.listener.ICarDataInterface
import com.example.drivelocator.model.CarDataModel
import android.util.Log

import com.example.drivelocator.utils.CarAlgoSelector
import com.example.drivelocator.utils.WaypointsDataStore

class MainActivity : AppCompatActivity() {
    private lateinit var carDataModel: CarDataModel
    private var binding: ActivityMainBinding? = null
    private lateinit var iCarDataInterface: ICarDataInterface
    private val TAG = MainActivity::class.simpleName
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding?.root)
        init()
        setCarData()
        viewWaypoints()
    }

    private fun init(){
        iCarDataInterface = CarAlgoSelector()
    }
    private fun setCarData() {
        binding?.carLocation?.setOnClickListener {
            carDataModel = CarDataModel(
                getString(R.string.car_name),
                getString(R.string.latitude).toDouble(),
                getString(R.string.longitude).toDouble() )
            iCarDataInterface.carInformation(carDataModel)
        }
    }

    private fun viewWaypoints() {
        binding?.waypointsHistory?.setOnClickListener {
            val historicalWaypointsList = WaypointsDataStore.getHistoricalWaypointsData()

            if (historicalWaypointsList.isNotEmpty()) {
                Log.i(TAG, "Available waypoints: $historicalWaypointsList")
            } else {
                Toast.makeText(this, "No saved waypoints found", Toast.LENGTH_SHORT).show()
                Log.d(TAG, "The list of waypoints is empty")
            }
        }
    }
    override fun onDestroy() {
        super.onDestroy()
        WaypointsDataStore.clearWaypoints()
    }
}