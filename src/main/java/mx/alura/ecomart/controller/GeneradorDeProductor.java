package mx.alura.ecomart.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/generador")
public class GeneradorDeProductor {
    private final ChatClient chatClient;

    public GeneradorDeProductor(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/productos")
    String crearProductos() {
        String queryInput = "Genera 5 productos ecologicos";
        return this.chatClient.prompt()
                .user(queryInput)
                .call()
                .content();
    }
}