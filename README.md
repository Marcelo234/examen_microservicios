# Sistema escolar (microservicios)

Este repositorio contiene microservicios en Java 21 con Spring Boot y Spring Cloud:

- `configserver`: Spring Cloud Config Server (perfil **native**, archivos en `classpath:/config/`)
- `eurekaserver`: Eureka Server
- `apigateway`: Spring Cloud Gateway
- `cursos`, `estudiantes`, `profesores`: microservicios de dominio

## Config Server

Cada cliente incluye en su `application.properties`:

- `spring.application.name=...` (debe coincidir con el archivo `config/<nombre>.properties` en el Config Server)
- `spring.config.import=optional:configserver:http://localhost:8888`

Orden recomendado al levantar todo:

1. `configserver` (puerto **8888**)
2. `eurekaserver` (puerto **8761**)
3. Microservicios y `apigateway`

En tests se usa `spring.cloud.config.enabled=false` para no depender del Config Server.

Cada módulo tiene su propio Gradle Wrapper (en `configserver`, copia `gradle-wrapper.jar` desde otro módulo si hace falta; ver `configserver/HELP.md`).
