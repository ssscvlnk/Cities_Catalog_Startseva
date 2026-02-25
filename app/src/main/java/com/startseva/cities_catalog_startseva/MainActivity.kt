package com.startseva.cities_catalog_startseva

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.startseva.cities_catalog_startseva.model.City
import com.startseva.cities_catalog_startseva.ui.theme.Cities_Catalog_StartsevaTheme
import  androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.startseva.cities_catalog_startseva.data.Datasource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cities_Catalog_StartsevaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CityCatalogApp()
                }
            }
        }
    }
}
@Composable
fun CityCard(city: City, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column {
            Image(
                painter = painterResource(city.imageResourceId),
                contentDescription = stringResource(city.titleResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(city.titleResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = stringResource(city.descriptionResourceId),
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
@Composable
fun CityList(cityList: List<City>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(cityList) { city ->
            CityCard(
                city = city,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}
@Composable
fun CityCatalogApp() {
    CityList(
        cityList = Datasource().loadCityList()
    )
}
@Preview(showBackground = true)
@Composable
private fun CityCardPreview() {
    Cities_Catalog_StartsevaTheme {
        CityCard(
            City(
                R.string.city1,
                R.string.city1_description,
                R.drawable.city1
            )
        )
    }
}