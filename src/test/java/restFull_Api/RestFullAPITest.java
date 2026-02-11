package restFull_Api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.reporters.XMLConstants;
import restutils.RestUtils;
import uitls.PropertiesUtils;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static restFull_Api.PayLoads.getCreatePayLoadFromMap;


public class RestFullAPITest {

    @Test
    public void createAirLine() throws IOException {

        Properties pro = PropertiesUtils.loadDataFromJSONProperties();
        String env = "nv";
        String endPoint = pro.get("endpoint").toString();
        System.out.println(endPoint);
        // String payLoad = getCreatePayload("Apple MacBook Pro 17","2026","50999.0","Intel Core i10","10 TB");
        Map<String, Object> payload = getCreatePayLoadFromMap("Apple MacBook Pro 20", "2026", "50999.0", "Intel Core i10", "10 TB");
        //  Response response = RestUtils.performPost(endPoint,payLoad,new HashMap<>());
        Response response = RestUtils.performPost(endPoint, payload, new HashMap<>());
        Assert.assertEquals(response.getStatusCode(), 200);

    }
}
