package org.example;

import POJO.CountryData;
import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import junit.framework.TestCase;

import java.util.Iterator;
import java.util.List;

/**
 * Unit test for simple App.
 */
public class AppTest 
    extends TestCase
{
    public static void main(String[] args) {
        Response response = RestAssured.given()
                .baseUri("https://restcountries.com")
                .when().get("/v3.1/all?fields=name,flags,cca2,timezones");

        //System.out.println(response.body().asString());
        List<CountryData> countryDataList = response.as(new TypeRef<List<CountryData>>() {
        });

        Iterator<CountryData> iterator = countryDataList.iterator();

        while (iterator.hasNext()){
            CountryData country = iterator.next();
            System.out.println("Country: "+country.name.common);
            System.out.println("Code: "+country.cca2);
            System.out.println("Timezone: "+country.timezones);
        }
    }
}
