package com.example.demo.ViewModelClass

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.model.UserDataResponse
import com.example.demo.utilClass.RetrofitInstance
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * ViewModel file to fetch user details from the dummy API
 * Date: 14-01-2025
 */
class HomeViewModel : ViewModel() {

    var userLiveData = MutableLiveData<UserDataResponse>()

    private val _isLoading = MutableLiveData<Boolean>(false)

    val isLoading: LiveData<Boolean> = _isLoading

  //  private val _numberList = MutableStateFlow<List<Int>>()
    /**
     * Function to launch coroutine to fetch userdata
     */
    fun getUserData() {
        _isLoading.postValue(true)
        viewModelScope.launch {
         //   getUserDataDetails()
            produceser().collect {
                Log.d("TAG--1", "consume: $it" )
            }

         /*   produceser().collect {
                Log.d("TAG--2", "consume: $it" )
            }
*/        }

        viewModelScope.launch {
            produceser().collect {
                delay(2500)
                Log.d("TAG--2", "consume: $it" )
            }
        }
    }

    /**
     * Function to call API to fetch user data from the server
     */
    private fun getUserDataDetails() {
        RetrofitInstance.api.getUserData().enqueue(object : Callback<UserDataResponse> {
            override fun onResponse(
                call: Call<UserDataResponse>,
                response: Response<UserDataResponse>
            ) {
                if (response.body() != null) {
                    userLiveData.value = response.body()
                    _isLoading.postValue(false)
                } else {
                    return
                }
            }

            override fun onFailure(call: Call<UserDataResponse>, t: Throwable) {
                Log.d("TAG", t.message.toString())
            }

        }
        )
    }


private fun produceserold() : Flow<Int> {
    var immutableTempList = listOf(1, 2, 3, 4, 5)
    val tempArrayList = ArrayList<Int>(10)
    return flow {
        for (i in immutableTempList) {
            tempArrayList.add(i)
            kotlinx.coroutines.delay(1000)
            emit(i)
        }
    }
}

    fun produceser(): Flow<Int>
    {
        val mutableSharedFlow = MutableSharedFlow<Int>()
        viewModelScope.launch {
            for (i in 1..10) {
                delay(1000)
                mutableSharedFlow.emit(i)
            }
        }
        return mutableSharedFlow
    }

}