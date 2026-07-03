# 🧹 Validador Limpieza de Texto

**Práctica SENA — Calidad del Software (Análisis y Desarrollo de Software)**

Aplicación de consola en **Java** que normaliza cadenas de texto aplicando las siguientes reglas:

- Elimina espacios en blanco al inicio y final
- Reemplaza múltiples espacios consecutivos por uno solo
- Elimina caracteres de tabulación (`\t`), retornos de carro (`\r`) y saltos de línea (`\n`)
- Convierte el texto a **formato Nombre Propio** (primera letra de cada palabra en mayúscula, las demás en minúscula)

Ejemplo: `"   jUaN      pÉrez\t\nGARCIA   "` → `"Juan Pérez Garcia"`

---

## 📁 Estructura del proyecto

```
validador-limpieza-texto/
├── src/
│   ├── com/sena/limpiaTexto/
│   │   ├── LimpiaTexto.java      → Lógica de normalización
│   │   └── Main.java             → Demo interactiva con 20 ejemplos
│   └── com/sena/testFuncion/
│       └── Main.java             → Suite de pruebas automatizadas
├── out/                           → clases compiladas
├── pruebas.txt                    → archivo con 50 casos de prueba (pipe)
└── textoPruebas.txt               → archivo con 6 casos (formato 2 líneas)
```

---

## 🚀 Cómo ejecutar

### Compilar

```bash
javac -d out src/com/sena/limpiaTexto/*.java src/com/sena/testFuncion/*.java
```

### Ejecutar demo de limpieza

```bash
java -cp out com.sena.limpiaTexto.Main
```

Menú interactivo con:
1. **20 ejemplos predefinidos** — muestra entrada, salida y verificación
2. **Modo interactivo** — ingresá cualquier texto y seguí el proceso paso a paso
3. **Salir**

### Ejecutar suite de pruebas

```bash
java -cp out com.sena.testFuncion.Main
```

Menú interactivo con:
1. **Ejecutar pruebas** — corre los casos desde `textoPruebas.txt` y muestra resumen
2. **Agregar prueba** — ingresá entrada y resultado esperado, se guarda en el archivo
3. **Probar texto personalizado** — probá la función sin guardar nada
4. **Ver estadísticas** — consultá los resultados de la última ejecución
5. **Salir**

---

## 🧪 Casos de prueba

### `textoPruebas.txt` (6 casos — formato 2 líneas)

```
jUaN      pÉrez\tGARCIA       → Juan Pérez Garcia       ✓
   hola   MUNDO                → Hola Mundo              ✓
MARIA \r\n JOSE                → Maria Jose              ✓
   texto  con    varios  esp.  → Texto Con Varios Espacios ✓
Ana                            → Ana                     ✓
FALLARA a proposito            → Fallara A Proposito ✗   (última falla)
```

### `pruebas.txt` (50 casos — formato pipe `|`)

Cubre: caracteres de control, acentos, números, mayúsculas, minúsculas, casos borde (vacío, solo espacios, solo tabs), nombres compuestos, etc.

---

## 📐 Pipeline de transformación

| Paso | Operación | Regex |
|------|-----------|-------|
| 1 | `\t\r\n` → espacio | `[\t\r\n]` → `" "` |
| 2 | Trim | `trim()` |
| 3 | Colapsar espacios | `\s+` → `" "` |
| 4 | Title Case por palabra | `toUpperCase()` / `toLowerCase()` |

---

## 🛠️ Requisitos

- Java 11+
- Compilador `javac`

---

## 📄 Licencia

Proyecto académico — SENA Centro de Comercio y Turismo Regional Quindío.
Instructor: Hernán Henao Hernández.
