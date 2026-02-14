package org.jeevitha;

import org.jeevitha.http.Client;
import org.jeevitha.rest.RetroClient;
import org.jeevitha.rest.models.Photo;
import retrofit2.Retrofit;


import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        String arg = "rest";
        if(args.length > 0)
        {
            arg = args[0];
        }
        switch(arg){
            case "http":
                Client client = new Client();
                String response = client.get("https://example.com");
                System.out.println(response);
            case "rest":
                RetroClient retroClient = new RetroClient();
                var photos = retroClient.getApi().getPhotos().execute().body();

                for(int i=0;i<2;i++){
                    Photo photo = photos.get(i);
                    Path albumDir = Path.of("albums");
                    Files.createDirectories(albumDir); // <-- critical
                    String url = photo.getDownloadUrl();
                    String filename = url.substring(url.lastIndexOf("/")+1)+".jpg";
                    Path outputFile = albumDir.resolve(filename);
                    System.out.println(outputFile);
                  try(InputStream in = new URL(url).openStream()){
                        Files.copy(in, outputFile, StandardCopyOption.REPLACE_EXISTING);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
        }
    }
}