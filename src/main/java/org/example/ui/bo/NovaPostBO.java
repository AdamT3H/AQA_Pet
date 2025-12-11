package org.example.ui.bo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.models.NovaPostGetCityResModel;
import org.example.models.NovaPostGetOblastResModel;
import org.example.models.NovaPostGetWareHouseResModel;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class NovaPostBO {
    public List<NovaPostGetOblastResModel> getOblast() {
        HttpRequest getOblastReq = HttpRequest
                .newBuilder()
                .uri(URI.create("http://127.0.0.1:3000/api/get_oblast"))
                .GET()
                .build();

        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .build();

        try {
            HttpResponse<String> getOblastRes = client.send(getOblastReq, HttpResponse.BodyHandlers.ofString());

            System.out.println(getOblastRes);
            System.out.println("\nbody: " + getOblastRes.body());

            ObjectMapper mapper = new ObjectMapper();

            List<NovaPostGetOblastResModel> oblastList = mapper.readValue(
                    getOblastRes.body(),
                    new com.fasterxml.jackson.core.type.TypeReference<List<NovaPostGetOblastResModel>>() {}
            );


            System.out.println("\nbody obj: ");
            oblastList.forEach(System.out::println);

            return oblastList;
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void validateOblast(List<NovaPostGetOblastResModel> actualRes, List<NovaPostGetOblastResModel> expectedRes) {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(actualRes.size(), expectedRes.size(), "size mismatch");

        for (int i = 0; i < expectedRes.size(); i++) {
            NovaPostGetOblastResModel a = actualRes.get(i);
            NovaPostGetOblastResModel e = expectedRes.get(i);

            softAssert.assertEquals(a.getRef(), e.getRef(), "Ref mismatch at index " + i);
            softAssert.assertEquals(a.getDescription(), e.getDescription(), "Description mismatch at index " + i);
            softAssert.assertEquals(a.getRegionType(), e.getRegionType(), "Region type mismatch at index " + i);
            softAssert.assertEquals(a.getAreasCenter(), e.getAreasCenter(), "Areas center mismatch at index " + i);
        }

        softAssert.assertAll();
    }

    public List<NovaPostGetCityResModel> getCity() {
        String oblast = "dcaad735-4b33-11e4-ab6d-005056801329";
        String city = "Львів";

        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

        String url =
                "http://127.0.0.1:3000/api/get_city" +
                        "?RefOblast=" + oblast +
                        "&InputByUser_City=" + encodedCity;

        HttpRequest getCityReq = HttpRequest
                .newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .build();

        try {
            HttpResponse<String> getCityRes = client.send(getCityReq, HttpResponse.BodyHandlers.ofString());

            System.out.println(getCityRes);
            System.out.println("\nbody: " + getCityRes.body());

            ObjectMapper mapper = new ObjectMapper();

            List<NovaPostGetCityResModel> cityList = mapper.readValue(
                    getCityRes.body(),
                    new com.fasterxml.jackson.core.type.TypeReference<List<NovaPostGetCityResModel>>() {}
            );


            System.out.println("\nbody obj: ");
            cityList.forEach(System.out::println);

            return cityList;
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void validateCity(List<NovaPostGetCityResModel> actualRes, List<NovaPostGetCityResModel> expectedRes) {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(actualRes.size(), expectedRes.size(), "size mismatch");

        for (int i = 0; i < expectedRes.size(); i++) {
            NovaPostGetCityResModel a = actualRes.get(i);
            NovaPostGetCityResModel e = expectedRes.get(i);

            softAssert.assertEquals(a.getRef(), e.getRef(), "Ref mismatch at index " + i);
            softAssert.assertEquals(a.getDescription(), e.getDescription(), "Description mismatch at index " + i);
            softAssert.assertEquals(a.getRegion(), e.getRegion(), "Region mismatch at index " + i);
            softAssert.assertEquals(a.getArea(), e.getArea(), "Area mismatch at index " + i);
            softAssert.assertEquals(a.getSettlementTypeDescription(), e.getSettlementTypeDescription(), "SettlementTypeDescription mismatch at index " + i);
            softAssert.assertEquals(a.getIndex1(), e.getIndex1(), "Index1 mismatch at index " + i);
            softAssert.assertEquals(a.getLatitude(), e.getLatitude(), "Latitude mismatch at index " + i);
            softAssert.assertEquals(a.getLongitude(), e.getLongitude(), "Longitude mismatch at index " + i);
        }

        softAssert.assertAll();
    }

    public List<NovaPostGetWareHouseResModel> getWareHouse(String cityName, String houseInput) {
        String encodedCity = URLEncoder.encode(cityName, StandardCharsets.UTF_8);
        String url = "http://127.0.0.1:3000/api/get_wareHouse" +
                "?nameCity=" + encodedCity;
        if (houseInput != null && !houseInput.isEmpty()) {
            url += "&InputByUser_House=" + URLEncoder.encode(houseInput, StandardCharsets.UTF_8);
        }

        HttpRequest getWarehouseReq = HttpRequest
                .newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .build();

        try {
            HttpResponse<String> getWarehouseRes = client.send(getWarehouseReq, HttpResponse.BodyHandlers.ofString());

            System.out.println(getWarehouseRes);
            System.out.println("\nbody: " + getWarehouseRes.body());

            ObjectMapper mapper = new ObjectMapper();
            List<NovaPostGetWareHouseResModel> warehouseList = mapper.readValue(
                    getWarehouseRes.body(),
                    new com.fasterxml.jackson.core.type.TypeReference<List<NovaPostGetWareHouseResModel>>() {}
            );

            System.out.println("\nbody obj: ");
            warehouseList.forEach(System.out::println);

            return warehouseList;
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void validateWareHouse(List<NovaPostGetWareHouseResModel> actualRes, List<NovaPostGetWareHouseResModel> expectedRes) {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(actualRes.size(), expectedRes.size(), "size mismatch");

        for (int i = 0; i < expectedRes.size(); i++) {
            NovaPostGetWareHouseResModel a = actualRes.get(i);
            NovaPostGetWareHouseResModel e = expectedRes.get(i);

            softAssert.assertEquals(a.getRef(), e.getRef(), "Ref mismatch at index " + i);
            softAssert.assertEquals(a.getDescription(), e.getDescription(), "Description mismatch at index " + i);
            softAssert.assertEquals(a.getNumber(), e.getNumber(), "Number mismatch at index " + i);
            softAssert.assertEquals(a.getCityDescription(), e.getCityDescription(), "CityDescription mismatch at index " + i);
            softAssert.assertEquals(a.getShortAddress(), e.getShortAddress(), "ShortAddress mismatch at index " + i);
        }

        softAssert.assertAll();
    }
}
