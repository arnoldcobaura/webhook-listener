# Receptor de Webhooks

Una aplicación simple en Spring Boot que escucha eventos de webhook y los registra en la consola.

## Descripción

Este proyecto proporciona un endpoint de API REST que puede recibir eventos de webhook desde servicios externos. Está construido usando Spring Boot y Java 17.

## Características

- Endpoint simple de webhook para recibir peticiones POST
- Registra los payloads recibidos en la consola
- Construido con Spring Boot 3.4.10

## Requisitos previos

- Java 17 o superior
- Maven 3.6+ o usar el wrapper de Maven incluido

## Instalación

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/tuusuario/webhook-listener.git
   cd webhook-listener
   ```

2. Construir el proyecto:
   ```bash
   ./mvnw clean install
   ```

## Ejecutar la aplicación

Utiliza el wrapper de Maven para ejecutar la aplicación:

```bash
./mvnw spring-boot:run
```

La aplicación se iniciará en el puerto 8080 por defecto.

## Documentación de la API

### Endpoint de Webhook

- **URL**: `/webhook/receive`
- **Método**: `POST`
- **Content-Type**: Cualquiera
- **Cuerpo de la petición**: Cualquier payload JSON o string válido
- **Respuesta**: "WebHook recibido correctamente"

## Ejemplo de uso

Enviar un evento de webhook usando curl:

```bash
curl -X POST http://localhost:8080/webhook/receive \
  -H "Content-Type: application/json" \
  -d '{"event":"usuario_creado","data":{"id":123,"nombre":"Juan Pérez"}}'
```

El payload será registrado en la consola.

## Personalización

Para personalizar la aplicación, puedes modificar los siguientes archivos:

- `src/main/resources/application.properties` - Configurar ajustes de Spring Boot
- `WebhookController.java` - Modificar la lógica de manejo de webhooks

## Licencia

[Licencia MIT](LICENSE)
