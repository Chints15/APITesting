package userManagement;


import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;


public class FileUploadDownload {

    @Test
    public void validateFileUpload(){
        // Create a Java File object pointing to the local file.
        File file= new File("resources/TestData/upload/sample.txt");
        // Create a Java File object pointing to the local file.
        Response resp=
               given()
                       // Attach the file using multipart form data.
                       // "file" is the multipart field name expected by HTTPBin.
                        .multiPart("file",file)
                        .when()
                        .post("https://httpbin.org/post");

        resp.then().statusCode(200);
        // Print response to inspect uploaded file information.
        System.out.println(resp.asPrettyString());
    }

    @Test
    public void downloadFile() throws IOException {

        Response resp=
                given()
                        .when()
                        .get("https://httpbin.org/bytes/1024");
        // Validate successful response.
        resp.then().statusCode(200);
        System.out.println(resp);
        System.out.println(resp.getBody());

        // Extract the binary response body as byte array.
        byte[] fileData = resp.asByteArray();

// Define the location where the downloaded file should be saved.
        Path downloadPath= Paths.get("resources/TestData/download/downloadFile.bin");

        // Create the parent directory if it does not already exist.
        Files.createDirectories(downloadPath.getParent());

        // Write the downloaded binary content into the destination file.
        Files.write(downloadPath, fileData);

        // Print successful download message.
        System.out.println("File downloaded successfully");

        // Print the number of downloaded bytes.
        System.out.println("Downloaded size: " + fileData.length);

        // Verify that the downloaded file exists.
        Assert.assertTrue(Files.exists(downloadPath));

// Verify that the downloaded file is not empty.
        Assert.assertTrue(Files.size(downloadPath) > 0);

// Verify the expected number of downloaded bytes.
        Assert.assertEquals(fileData.length, 1024);

    }
}
