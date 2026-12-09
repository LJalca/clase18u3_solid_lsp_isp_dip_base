# Taller Sesión 18 (Unidad 3) — SOLID Completo (LSP, ISP, DIP) y Hook Práctico

**Institución:** ESPAM MFL • Carrera de Desarrollo de Software  
**Asignatura:** Programación Orientada a Objetos (`CDS-0201`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesión:** Miércoles `09/12/2026`

---

## 1. Contenido del Repositorio

- `guia_ta_refactor_isp_dip_poo_clase18.md`: **Guía de Trabajo Autónomo (TA)** para analizar `ServicioMonolitico.java` y diseñar un Hook básico.
- `.agents/hooks/hooks.json`: **Ejemplo práctico de Hooks en agentes de IA** conectado con compilación automática tras editar clases SOLID.
- `src/ServicioMonolitico.java`: clase de referencia con fallas de diseño para análisis TA.
- `src/MetodoEnvio.java`, `src/EnvioTerrestre.java`, `src/CanalNotificacion.java`, `src/EnviadorCorreo.java`, `src/EnviadorSms.java`, `src/PedidoHook.java`: contratos base ya listos.
- `src/EnvioRetiroTienda.java`: **`TODO 1`** (LSP — sustitución segura con tarifa `0.00`).
- `src/NotificadorEmail.java` y `src/NotificadorSms.java`: **`TODO 2`** (ISP — interfaces específicas sin métodos vacíos).
- `src/GestorPedidos.java`: **`TODO 3`** (DIP — usar `CanalNotificacion` inyectado por constructor).
- `src/ProcesadorConHook.java`: **`TODO 4`** (Hook — registrar y ejecutar `PedidoHook` automáticamente).
- `src/Main.java`: clase principal lista para ejecutar desde el inicio.

---

## 2. Compilar y Ejecutar en Consola (JDK 17)

```bash
javac -d out src/*.java
java -cp out Main
```

---

## 3. Salida Esperada de Referencia al Completar Todos los `TODO`

```text
[Email] Pedido: PED-101 (Terrestre, $4.50)
  [Hook] Auditoria registrada para PED-101
[SMS -> 099000111] PED-102 (Retiro en tienda, $0.00)
  [Hook] Auditoria registrada para PED-102
```

---

## 4. Flujo Obligatorio de Trabajo en GitHub Público

1. Haz **Fork** o crea tu **repositorio público propio** en GitHub a partir de este repositorio base.
2. Crea un **Issue** por cada `TODO` (`TODO 1`..`TODO 4`).
3. Crea una **rama** nueva desde `main` por cada Issue.
4. Resuelve el `TODO`, compila y prueba (`javac -d out src/*.java && java -cp out Main`), haz `commit` y `push`.
5. Abre un **Pull Request** hacia `main` y fusiónalo.
6. En Moodle entrega tu **informe PDF** (tabla TA de `guia_ta_refactor_isp_dip_poo_clase18.md` y capturas de consola) junto con el **enlace público a tu repositorio en GitHub**.
