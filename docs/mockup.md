# Mockup – Pantalla principal

Ventana `VentanaPrincipal` (BorderLayout):

```
+--------------------------------------------------------------------------+
| Botiquín - Medicamentos                                          [_][□][X]|
+--------------------------------------------------------------------------+
| ┌ Datos del medicamento ───────────────────────────────────────────────┐ |  NORTH
| │ Nombre:           [____________________]  Principio activo: [_______] │ |  (formulario)
| │ Uso:              [____________________]  Forma:   [Tableta       ▼] │ |
| │ Vencimiento (AAAA-MM-DD): [__________]                               │ |
| └──────────────────────────────────────────────────────────────────────┘ |
+--------------------------------------------------------------------------+
| ID | Nombre             | Principio activo | Uso            | Forma   | Venc.      |  CENTER
|----+--------------------+------------------+----------------+---------+------------|  (JTable con
|  1 | Paracetamol 500 mg | Paracetamol      | Dolor y fiebre | Tableta | 2027-06-30 |   scroll)
|  2 | Ibuprofeno 400 mg  | Ibuprofeno       | Dolor e infl.  | Cápsula | 2027-01-15 |
|  3 | Loratadina jarabe  | Loratadina       | Alergias       | Jarabe  | 2026-12-31 |
|    |                    |                  |                |         |            |
+--------------------------------------------------------------------------+
|              [ Agregar ]     [ Modificar ]     [ Eliminar ]              |  SOUTH
+--------------------------------------------------------------------------+   (siempre visibles)
```

## Comportamiento

- Al abrir, la tabla se carga desde PostgreSQL (`MedicamentoDAO.listar()`).
- Al seleccionar una fila, sus datos se copian al formulario.
- **Agregar**: crea un medicamento con los datos del formulario.
- **Modificar**: actualiza el medicamento seleccionado con los datos del formulario.
- **Eliminar**: borra el medicamento seleccionado (previa confirmación).
- Forma: lista desplegable con Tableta, Cápsula, Jarabe, Crema, Gotas, Inyectable.
