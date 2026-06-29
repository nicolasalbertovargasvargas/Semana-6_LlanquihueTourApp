# LlanquihueTourApp – Semana 6

## Objetivo de esta semana

Implementar una jerarquía de clases con herencia simple para representar los distintos servicios turísticos que ofrece la agencia Llanquihue Tour. Se diseñó una superclase con atributos comunes y tres subclases especializadas, aplicando `super()` en constructores y sobrescritura del método `toString()`.

---

## Clases creadas

```
LlanquihueTourApp/
└── src/
    ├── model/
    │   ├── ServicioTuristico.java  → Superclase base (nombre, duracionHoras)
    │   ├── RutaGastronomica.java   → Hereda de ServicioTuristico (numeroDeParadas)
    │   ├── PaseoLacustre.java      → Hereda de ServicioTuristico (tipoEmbarcacion)
    │   └── ExcursionCultural.java  → Hereda de ServicioTuristico (lugarHistorico)
    ├── data/
    │   └── GestorServicios.java    → Crea 2 instancias de cada subclase
    └── ui/
        └── Main.java               → Llama a GestorServicios y muestra resultados
```

### Jerarquía de herencia

```
ServicioTuristico
        ▲
┌───────┼───────┐
RutaGastronomica  PaseoLacustre  ExcursionCultural
```

### Atributos por clase

| Clase | Atributos heredados | Atributo propio |
|---|---|---|
| `ServicioTuristico` | — | `nombre`, `duracionHoras` |
| `RutaGastronomica` | `nombre`, `duracionHoras` | `numeroDeParadas` |
| `PaseoLacustre` | `nombre`, `duracionHoras` | `tipoEmbarcacion` |
| `ExcursionCultural` | `nombre`, `duracionHoras` | `lugarHistorico` |

---

## Instrucciones para ejecutar Main

### En NetBeans

1. Abre NetBeans IDE.
2. Ve a **File → Open Project** y selecciona la carpeta `LlanquihueTourApp`.
3. Haz clic derecho sobre el proyecto → **Build** (o `F11`).
4. Haz clic derecho sobre el proyecto → **Run** (o `F6`).
5. La salida se mostrará en la consola de NetBeans.

### Desde línea de comandos

```bash
# Compilar
javac -d out src/model/ServicioTuristico.java src/model/RutaGastronomica.java src/model/PaseoLacustre.java src/model/ExcursionCultural.java src/data/GestorServicios.java src/ui/Main.java

# Ejecutar
java -cp out ui.Main
```

---

## Autor

- **Nombre:** Nicolás Vargas  
- **Asignatura:** Desarrollo Orientado a Objetos I  
- **Institución:** DuocUC Online  
- **Semana:** 6 – Experiencia 3
