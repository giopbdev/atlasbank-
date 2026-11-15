# Uso de `@RestControllerAdvice` paso a paso

En esta aplicación, `GlobalExceptionHandler` centraliza la conversión de
excepciones de negocio a respuestas HTTP. Así, los servicios pueden indicar
qué salió mal lanzando una excepción, y una sola clase define cómo comunicar
ese error a los clientes de la API.

## 1. Se produce una excepción

Un servicio valida una condición y lanza una excepción cuando no puede
continuar. Por ejemplo, `TransferService` lanza:

- `AccountNotFoundException` si no encuentra una de las cuentas.
- `AccountNotActiveException` si una cuenta no está activa.
- `InsufficientFoundsException` si el saldo no cubre el importe.

Las excepciones de negocio extienden `RuntimeException`. Sus constructores
guardan un mensaje que describe el problema.

## 2. La excepción sale del controlador

El controlador llama al servicio. Si el servicio lanza una excepción y el
controlador no la captura, Spring MVC se encarga de buscar un manejador. No es
necesario envolver cada llamada del controlador en un `try/catch` para estos
casos.

## 3. Spring encuentra el advice global

`GlobalExceptionHandler` está anotada con `@RestControllerAdvice`. Spring
detecta esta clase y permite que sus métodos manejen excepciones lanzadas desde
los controladores REST de la aplicación.

`@RestControllerAdvice` combina el comportamiento de `@ControllerAdvice` con
la escritura de la respuesta en el cuerpo HTTP, como sucede con
`@ResponseBody`. Por eso, el objeto que devuelve cada método se serializa como
respuesta —normalmente JSON—, en lugar de interpretarse como el nombre de una
vista.

## 4. Se selecciona un método con `@ExceptionHandler`

Cada método anotado con `@ExceptionHandler` se asocia a un tipo de excepción.
Spring invoca el método que corresponda a la excepción lanzada:

| Excepción | Método del handler | Estado HTTP |
| --- | --- | --- |
| `AccountNotFoundException` | `handleAccountNotFound` | `404 Not Found` |
| `InsufficientFoundsException` | `handleInsufficientFoundsException` | `422 Unprocessable Entity` |
| `AccountNotActiveException` | `hadleAccountNotActiveException` | `422 Unprocessable Entity` |
| Cualquier otra `Exception` | `handleGeneral` | `500 Internal Server Error` |

Es preferible corregir el nombre `hadleAccountNotActiveException` a
`handleAccountNotActiveException` por consistencia y legibilidad. El nombre
del método no determina qué excepción maneja; esa asociación la define
`@ExceptionHandler`.

## 5. El handler construye el cuerpo de respuesta

Los métodos devuelven `ProblemDetail`, una estructura de Spring para
representar errores HTTP. En este handler:

- `ProblemDetail.forStatusAndDetail(status, detail)` define el estado y el
  detalle del error.
- `setTitle(...)` agrega un título legible.
- `ex.getMessage()` reutiliza el mensaje de la excepción como detalle.

Por ejemplo, una cuenta inexistente produce una respuesta `404` cuyo detalle
proviene del mensaje de `AccountNotFoundException`. Spring serializa el
`ProblemDetail` como cuerpo de la respuesta REST.

## 6. El cliente recibe el error HTTP

El resultado es una respuesta HTTP con el estado y la información del problema.
Conceptualmente, una cuenta no activa podría verse así:

```http
HTTP/1.1 422 Unprocessable Entity
Content-Type: application/problem+json
```

```json
{
  "title": "Cuenta no activa!",
  "status": 422,
  "detail": "La cuenta 42 no está activa. Estado actual: BLOCKED"
}
```

Los campos adicionales que Spring incluya, como `type` o `instance`, pueden
depender de la configuración y del contexto de la petición.

## Importante: firma del handler general

En el código actual, `handleGeneral` está anotado para manejar
`Exception.class`, pero recibe un parámetro de tipo
`InsufficientFoundsException`:

```java
@ExceptionHandler(Exception.class)
public ProblemDetail handleGeneral(InsufficientFoundsException ex) {
    // ...
}
```

La firma debe ser compatible con el tipo que el método maneja. Para que sea un
fallback para excepciones generales, el parámetro debe ser `Exception`:

```java
@ExceptionHandler(Exception.class)
public ProblemDetail handleGeneral(Exception ex) {
    var problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.INTERNAL_SERVER_ERROR, "Error del servicio!");

    problem.setTitle("Error interno!");
    return problem;
}
```

Así, las excepciones específicas siguen usando sus handlers y las demás
excepciones pueden llegar al handler general. El ejemplo mantiene el detalle
genérico para no exponer información interna al cliente.

## Resumen del flujo

```text
Controlador -> Servicio -> Se lanza una excepción
                          -> @RestControllerAdvice la intercepta
                          -> @ExceptionHandler crea un ProblemDetail
                          -> Spring devuelve estado HTTP y cuerpo JSON
```
