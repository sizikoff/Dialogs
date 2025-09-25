package com.amicus.myapplication;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by sizik on 25.09.2025.
 */
public class WeatherResponse {

    @SerializedName("main")
    Main main;

    @SerializedName("weather")
    List<Weather> weather;

    public class Main {
        @SerializedName("temp")
        float temp;
    }


    public class Weather {
        @SerializedName("description")
        String description;
    }
}
