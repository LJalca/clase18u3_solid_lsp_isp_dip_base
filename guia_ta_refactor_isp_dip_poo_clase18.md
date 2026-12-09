# Guía de Trabajo Autónomo (TA — 1.0h) — Sesión 18 (Unidad 3)

**Asignatura:** Programación Orientada a Objetos (`CDS-0201`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesión:** Miércoles `09/12/2026`  
**Tema:** Diagnóstico y refactorización de dependencias rígidas aplicando LSP, ISP, DIP y Hooks básicos

---

## Objetivo
Analizar `src/ServicioMonolitico.java` dentro del repositorio base para identificar dónde rompe **LSP**, **ISP** y **DIP**, y comprender cómo un **Hook** se integra usando interfaces limpias.

---

## 1. Matriz de Diagnóstico sobre `ServicioMonolitico.java`

Completa la tabla identificando cada problema y su solución limpia:

| Fragmento en `ServicioMonolitico` | Problema detectado | Principio violado (`LSP` / `ISP` / `DIP`) | Cómo queda en el diseño refactorizado |
| :--- | :--- | :---: | :--- |
| `MensajeroGigante` obliga a `enviarSms()` e `imprimirTicket()` vacíos en Email | | | |
| `private final MensajeroGigante mensajero = new ...` dentro de la clase | | | |
| `calcularTarifa("RETIRO_TIENDA", ...)` lanza `UnsupportedOperationException` | | | |

---

## 2. Diseño Sencillo de un Hook en Java vs en Agente de IA

1. **En Java (`PedidoHook`):** Si mañana quieres agregar un nuevo aviso automático al confirmar un pedido (por ejemplo, sumar puntos de fidelidad sin modificar `GestorPedidos` ni `ProcesadorConHook`), ¿qué principios SOLID se están cumpliendo al usar `PedidoHook`?
2. **En Agentes de IA (`.agents/hooks.json`):** Revisa el archivo real incluido en el repositorio base. Explica en 2 líneas qué hace el Hook cuando ocurre el evento `PostToolUse` después de usar `edit_file` o `write_file`.
