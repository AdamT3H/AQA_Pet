package org.example.ui.bo;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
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

@Slf4j
public class NovaPostBO {

    private <T> List<T> getList(String url, com.fasterxml.jackson.core.type.TypeReference<List<T>> typeRef) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            log.info("URL: {}", url);
            log.info("Response body: {}", response.body());

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response.body(), typeRef);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<NovaPostGetOblastResModel> getOblast() {
        String url = "http://127.0.0.1:3000/api/get_oblast";

        return getList(
                url,
                new com.fasterxml.jackson.core.type.TypeReference<>() {}
        );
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
        return  getList(url, new com.fasterxml.jackson.core.type.TypeReference<>() {});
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

        return  getList(url, new com.fasterxml.jackson.core.type.TypeReference<>() {});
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
