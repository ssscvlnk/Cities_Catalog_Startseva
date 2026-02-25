package com.startseva.cities_catalog_startseva.data

import com.startseva.cities_catalog_startseva.R
import com.startseva.cities_catalog_startseva.model.City

class Datasource {
    fun loadCityList() : List<City> {
        return listOf(
            City(
                titleResourceId = R.string.city1,
                descriptionResourceId = R.string.city1_description,
                imageResourceId = R.drawable.city1
            ),
            City(
                R.string.city2,
                R.string.city2_description,
                R.drawable.city2
            ),
            City(
                R.string.city3,
                R.string.city3_description,
                R.drawable.city3
            ),
            City(
                R.string.city4,
                R.string.city4_description,
                R.drawable.city4
            ),
            City(
                R.string.city5,
                R.string.city5_description,
                R.drawable.city5
            ),
            City(
                R.string.city6,
                R.string.city6_description,
                R.drawable.city6
            ),
            City(
                R.string.city7,
                R.string.city7_description,
                R.drawable.city7
            ),
            City(
                R.string.city8,
                R.string.city8_description,
                R.drawable.city8
            ),
            City(
                R.string.city9,
                R.string.city9_description,
                R.drawable.city9
            ),
            City(
                R.string.city10,
                R.string.city10_description,
                R.drawable.city10
            ),
        )
    }
}