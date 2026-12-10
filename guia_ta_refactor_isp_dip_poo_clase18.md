# Guía de Trabajo Autónomo (TA — 1.0h) — Sesión 18 (Unidad 3)

**Asignatura:** Programación Orientada a Objetos (`CDS-0201`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesión:** Miércoles `09/12/2026`  
**Tema:** Diagnóstico y refactorización de dependencias rígidas aplicando LSP, ISP y DIP, y el hook de agente del ejemplo

---

## Objetivo
Analizar `src/ServicioMonolitico.java` dentro del repositorio base para identificar dónde rompe **LSP**, **ISP** y **DIP**, y explicar el hook de agente del ejemplo de aula.

---

## 1. Matriz de Diagnóstico sobre `ServicioMonolitico.java`

Completa la tabla identificando cada problema y su solución limpia:

| Fragmento en `ServicioMonolitico` | Problema detectado | Principio violado (`LSP` / `ISP` / `DIP`) | Cómo queda en el diseño refactorizado |
| :--- | :--- | :---: | :--- |
| `MensajeroGigante` obliga a `enviarSms()` e `imprimirTicket()` vacíos en Email | | | |
| `private final MensajeroGigante mensajero = new ...` dentro de la clase | | | |
| `calcularTarifa("RETIRO_TIENDA", ...)` lanza `UnsupportedOperationException` | | | |

---

## 2. Hook de agente del ejemplo de aula

El ejemplo es la carpeta `clase18u3_ejemplo_lsp_isp_dip`. Antes de que el agente escriba o edite un `.java`, corre `punto-y-coma.py`.

1. ¿En qué momento corre ese hook y qué herramientas lo disparan en Antigravity y en Cursor?
2. Si el texto nuevo trae una línea de código sin `;`, ¿qué ocurre con el archivo? Mencione también un caso que el hook deja pasar.
