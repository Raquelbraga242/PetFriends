package com.example.PetFriends_Pedidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.google.auth.oauth2.GoogleCredentials;
import java.io.InputStream;

@SpringBootApplication
public class PetFriendsPedidosApplication {


    public static void main(String[] args) throws Exception {
        InputStream serviceAccount = PetFriendsPedidosApplication.class
                .getResourceAsStream("/gcp-key.json");
        GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccount);
        System.out.println("Credenciais carregadas com sucesso!");
    }

}