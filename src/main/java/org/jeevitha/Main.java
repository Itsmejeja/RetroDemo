package org.jeevitha;

import org.jeevitha.http.Client;
import org.jeevitha.rest.RetroClient;
import org.jeevitha.rest.models.Photo;
import retrofit2.Retrofit;

import java.io.IOException;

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
                for (Photo photo : photos) {
                    System.out.println(photo.getTitle());
                }
        }
    }
}