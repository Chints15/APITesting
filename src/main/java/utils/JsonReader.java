package utils;
import org.apache.commons.io.FileUtils;
import org.json.JSONObject;
import java.io.File;
import java.io.IOException;


public class JsonReader {
    public static String getTestData(String key) throws IOException {
  // Step 1: Call getJsonData() to read the JSON file,
  // and return the complete JSON data as a JSONObject
        JSONObject jsonObject= getJsonData();

        // Step 2: Use the get() method of JSONObject to retrieve
        // the value associated with the provided key (username)
        // The get() method returns an Object
        Object value = jsonObject.get(key);

        // Step 3: Typecast the Object into String
        // and return the extracted value to the calling method
        return (String) value;

    }
//read the file-> convert file to string-> convert string to json object
    public static JSONObject getJsonData() throws IOException {

        //pass the path of the testdata.json file
        File filename = new File("resources//TestData//testdata.json");
        //convert json file into string
        String jsonString = FileUtils.readFileToString(filename, "UTF-8");
    // Convert String directly into JSONObject
        //give jsonobject o that I can return it to the function everytime it get called
        JSONObject jsonObject = new JSONObject(jsonString);
        //returns full json data as object
        return jsonObject;
    }



}
