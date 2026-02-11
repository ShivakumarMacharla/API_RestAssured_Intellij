package restFull_Api;

import java.util.HashMap;
import java.util.Map;

public class PayLoads {

    public static String getCreatePayload(String name, String year, String price, String CPU_model, String hardDiskSize){
        String payload = "{\n" +
                "   \"name\": \""+name+"\",\n" +
                "   \"data\": {\n" +
                "      \"year\": "+year+",\n" +
                "      \"price\": "+price+",\n" +
                "      \"CPU model\": \""+CPU_model+"\",\n" +
                "      \"Hard disk size\": \""+hardDiskSize+"\"\n" +
                "   }\n" +
                "}";


        return payload;
    }

    public static Map<String,Object> getCreatePayLoadFromMap(String name, String year, String price, String CPU_model, String hardDiskSize){
        Map<String,Object> payload = new HashMap<>();

        payload.put("name",name);
        payload.put("year",year);
        payload.put("price",price);
        payload.put("CPU model",CPU_model);
        payload.put("hard Disk Size",hardDiskSize);

        return payload;

    }
}
