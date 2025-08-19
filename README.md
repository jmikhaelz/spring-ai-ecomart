# Ecomart


![Java](https://img.shields.io/badge/java-17%2B-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![Spring AI](https://img.shields.io/badge/Spring%20AI-6DB33F?logo=spring&logoColor=white)
![OpenAI](https://img.shields.io/badge/OpenAI-412991?logo=openai&logoColor=white)
![Flyway](https://img.shields.io/badge/Flyway-CC0202?logo=flyway&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?logo=swagger&logoColor=black)

Ecomart es un proyecto educativo diseñado para la formación y experimentación con modelos de Inteligencia Artificial (IA) integrados en aplicaciones Java utilizando [Spring AI](https://spring.io/projects/spring-ai). El objetivo principal es mostrar cómo se pueden implementar y consumir modelos de IA modernos (como OpenAI GPT y generación de imágenes) en aplicaciones web con Spring Boot.


## Características

- **Generación de productos ecológicos:** Utiliza modelos de lenguaje para crear descripciones de productos sostenibles.
- **Categorización automática:** Clasifica productos en categorías usando IA, demostrando el uso de prompts y selección dinámica de modelos.
- **Generación de imágenes:** Integra modelos de generación de imágenes para crear contenido visual a partir de descripciones textuales.
- **Contador de tokens:** Ejemplo de cómo medir el uso de tokens en prompts para optimizar el consumo de modelos.
- **Configuración avanzada de modelos:** Permite seleccionar modelos, ajustar parámetros como temperatura y gestionar opciones de reintentos.

## Estructura del Proyecto

```
src/
  main/
    java/mx/alura/ecomart/
      controller/
        GeneradorDeProductor.java
        GeneradorDeImagenesController.java
        CategorizadorDeProductos.java
      EcomartApplication.java
    resources/
      application.properties
  test/
    java/mx/alura/ecomart/
      EcomartApplicationTests.java
```

## Requisitos

- Java 17+
- Maven 3.9+
- Clave API de OpenAI (configurada en la variable de entorno `OPENAI_API_KEY`)

## Instalación

1. Clona el repositorio:
   ```sh
   git clone https://github.com/jmikhaelz/spring-ai-ecomart.git
   cd ecomart
   ```

2. Configura tu clave de OpenAI:
   ```sh
   export OPENAI_API_KEY=tu_clave_openai
   ```

3. Compila y ejecuta el proyecto:
   ```sh
   ./mvnw spring-boot:run
   ```

## Endpoints principales

| Método | Endpoint                      | Descripción                                 |
|--------|-------------------------------|---------------------------------------------|
| GET    | `/generador/productos`        | Genera productos ecológicos usando IA       |
| GET    | `/categorizador?producto=...` | Clasifica el producto en una categoría      |
| GET    | `/imagen?prompt=...`          | Genera una imagen basada en el prompt       |

## Ejemplo de uso

### Generar productos ecológicos

```sh
curl http://localhost:8080/generador/productos
```

### Categorizar un producto

```sh
curl "http://localhost:8080/categorizador?producto=cepillo"
```

### Generar una imagen

```sh
curl "http://localhost:8080/imagen?prompt=árbol ecológico"
```

## Personalización

Puedes modificar los prompts, modelos y parámetros en los controladores ubicados en [`src/main/java/mx/alura/ecomart/controller`](src/main/java/mx/alura/ecomart/controller).

La configuración de modelos y API keys se encuentra en [`src/main/resources/application.properties`](src/main/resources/application.properties).

---

## ¿Dónde puedo aprender más?

- [Documentación de Spring Boot](https://spring.io/projects/spring-boot)
- [Documentación de Spring Security](https://spring.io/projects/spring-security)
- [Documentación de Flyway](https://flywaydb.org/documentation/)
- [Swagger/OpenAPI](https://swagger.io/tools/swagger-ui/)
- [Spring AI](https://docs.spring.io/spring-ai/reference/)
- [OpenAI API](https://platform.openai.com/docs/api-reference)

---

## Créditos

- Práctica planificada por [Alura Latam](https://www.aluracursos.com/)
- Elaborado por: [jmikhaelz](https://www.linkedin.com/in/jmikhaelz/)


