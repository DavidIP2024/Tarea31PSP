## 5. Pruebas realizadas

### Prueba 1: URL correcta (200)

**URL utilizada:**

`https://example.com`

**Resultado esperado:**
- Código: 200.
- Significado: Éxito.
- Se muestra el número de caracteres.
- Se genera el archivo `pagina.html`.

**Captura:**
![PSP31.png](../../Im%C3%A1genes/Capturas%20de%20pantalla/PSP31.png)
### Prueba 2: Página inexistente (404)

**URL utilizada:**

`https://www.google.es/pagina-que-no-existe-123456`

**Resultado esperado:**
- Código: 404.
- Significado: Error del cliente.
- Se muestra el número de caracteres.

**Captura:**
![PSP312.png](PSP312.png)

### Prueba 3: URL incorrecta

**URL utilizada:**

`www.google.es`

**Resultado esperado:**

El programa muestra un mensaje indicando que la URL debe comenzar por `http://` o `https://`.

**Captura:**
![PSP313.png](PSP313.png)

### Prueba 4: Tiempo de espera agotado

**URL utilizada:**

`https://httpbin.org/delay/6`

**Resultado esperado:**

El programa muestra un mensaje indicando que se ha superado el tiempo límite de 4 segundos.

**Captura:**
![PSP314.png](../../Im%C3%A1genes/Capturas%20de%20pantalla/PSP314.png)

## Declaración de uso de IA

He utilizado ChatGPT como herramienta de apoyo para comprender las clases de Java relacionadas con las peticiones HTTP, organizar el código y revisar el control de errores.

He revisado la solución y he trabajado con ella para comprender su funcionamiento y poder explicar las decisiones tomadas en el programa.