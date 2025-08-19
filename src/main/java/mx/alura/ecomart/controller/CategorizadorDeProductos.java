package mx.alura.ecomart.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.knuddels.jtokkit.Encodings;
import com.knuddels.jtokkit.api.ModelType;

@RestController
@RequestMapping("/categorizador")
public class CategorizadorDeProductos {
        private final ChatClient chatClient;

        public CategorizadorDeProductos(ChatClient.Builder chatClientBuilder) {
                var model = "gpt-40-mini";
                this.chatClient = chatClientBuilder
                                .defaultOptions(ChatOptions.builder().model(model).build())
                                .build();
        }

        /*
         * Envio de parametro por URL
         * localhost:8080/categorizador?producto=cepillo
         */
        @GetMapping("")
        String categorizarProductos(String producto) {
                // rol de la IA
                var system = """
                                Actua como un categorizador de productos y debes responder solo el nombre
                                de la categoria del producto informado

                                Escoge una categoria de siguiente lista:

                                1. Higine Personal
                                2. Electronicos
                                3. Deportes
                                4. Otros

                                Ejemplo de uso:

                                Producto  : Pelota de futbol
                                Respuesta : Deporte
                                """;
                var tokens = contadorDeTokens(system, system);
                // System.out.println(tokens);
                // Implemetacion de seleccion de modelo dado por los tokens
                var model = "gpt-40-mini";
                return this.chatClient.prompt()
                                .system(system)
                                .user(producto)
                                .options(ChatOptions.builder()
                                                .model(model)
                                                .temperature(0.82)
                                                .build())
                                .advisors(new SimpleLoggerAdvisor())
                                .call()
                                .content();
        }

        private int contadorDeTokens(String system, String user) {
                var registry = Encodings.newDefaultEncodingRegistry();
                var enc = registry.getEncodingForModel(ModelType.GPT_4O_MINI);
                return enc.countTokens(system + user);
        }
}
