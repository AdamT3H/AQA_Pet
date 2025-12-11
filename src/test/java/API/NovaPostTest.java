package API;

import org.example.AllureUtils;
import org.example.models.NovaPostGetCityResModel;
import org.example.models.NovaPostGetOblastResModel;
import org.example.models.NovaPostGetWareHouseResModel;
import org.example.ui.bo.NovaPostBO;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class NovaPostTest {

    @Test
    void getOblastTest() {

        NovaPostBO novaPostBO = new NovaPostBO();

        List<NovaPostGetOblastResModel> actualOblasts = novaPostBO.getOblast();

        NovaPostGetOblastResModel expectedFirst = new NovaPostGetOblastResModel();
        expectedFirst.setRef("dcaad3d6-4b33-11e4-ab6d-005056801329");
        expectedFirst.setDescription("АРК");
        expectedFirst.setRegionType("область");
        expectedFirst.setAreasCenter("e71df018-4b33-11e4-ab6d-005056801329");

        List<NovaPostGetOblastResModel> expectedList = List.of(expectedFirst);

        AllureUtils.attachJson("Actual Oblasts", actualOblasts);
        AllureUtils.attachJson("Expected Oblasts", expectedList);

        novaPostBO.validateOblast(actualOblasts.subList(0, 1), expectedList);
    }

    @Test
    void getCityTest() {

        NovaPostBO novaPostBO = new NovaPostBO();

        List<NovaPostGetCityResModel> actualCities = novaPostBO.getCity();

        NovaPostGetCityResModel expectedFirst = new NovaPostGetCityResModel();
        expectedFirst.setRef("0dc42d14-4b3a-11e4-ab6d-005056801329");
        expectedFirst.setDescription("Львів");
        expectedFirst.setRegion("e4b03a8f-4b33-11e4-ab6d-005056801329");
        expectedFirst.setArea("dcaad735-4b33-11e4-ab6d-005056801329");
        expectedFirst.setSettlementTypeDescription("село");
        expectedFirst.setIndex1("53080");
        expectedFirst.setLatitude("47.863846000000000");
        expectedFirst.setLongitude("33.551752000000000");

        List<NovaPostGetCityResModel> expectedList = List.of(expectedFirst);

        AllureUtils.attachJson("Actual Oblasts", actualCities);
        AllureUtils.attachJson("Expected Oblasts", expectedList);

        novaPostBO.validateCity(actualCities.subList(0, 1), expectedList);
    }

    @Test
    void getWareHouseTest() {
        NovaPostBO novaPostBO = new NovaPostBO();

        List<NovaPostGetWareHouseResModel> actualWarehouses = novaPostBO.getWareHouse("Львів", null);

        NovaPostGetWareHouseResModel expectedFirst = new NovaPostGetWareHouseResModel();
        expectedFirst.setRef("1ec09d2e-e1c2-11e3-8c4a-0050568002cf");
        expectedFirst.setDescription("Відділення №1: вул. Городоцька, 359");
        expectedFirst.setNumber("1");
        expectedFirst.setCityDescription("Львів");
        expectedFirst.setShortAddress("Львів, Городоцька, 359");

        List<NovaPostGetWareHouseResModel> expectedList = List.of(expectedFirst);

        AllureUtils.attachJson("Actual Oblasts", actualWarehouses);
        AllureUtils.attachJson("Expected Oblasts", expectedList);

        novaPostBO.validateWareHouse(actualWarehouses.subList(0, 1), expectedList);
    }
}
