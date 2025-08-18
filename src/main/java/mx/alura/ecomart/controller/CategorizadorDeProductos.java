package mx.alura.ecomart.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categorizador")
public class CategorizadorDeProductos {
    private ChatClient chatClient;

    public void GeneradorDeProductor(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /*
     * Envio de parametro por URL
     * localhost:8080/categorizador?producto=cepillo
     */
    @GetMapping("")
    String categorizarProductos(String producto) {
        var system = "Tu eres un categorizador de productos"; // rol de la IA
        return this.chatClient.prompt()
                .system(system)
                .user(producto)
                .options(ChatOptions.builder().temperature(0.82).build())
                .call()
                .content();
    }
}
