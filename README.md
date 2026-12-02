# Cafetería - Gestión de descuentos (EA4 Proyecto integrador)

Aplicación Java (Swing + JDBC, sin frameworks) que calcula descuentos de pedidos de una cafetería.

## Estructura
- `modelo/`: Producto (abstracta), Bebida, Comida, Pedido
- `funcional/`: interfaz funcional `CalculoDescuento`
- `reglas/`: `ReglaDescuento` (interfaz), `DescuentoPorMonto` (lambda), `DescuentoPorCategoria`, `GestorDescuentos`
- `persistencia/`: `ConexionBD` (JDBC, try-catch SQLException y try-with-resources)
- `vista/`: `PanelDescuentos` (JPanel) y `VentanaPrincipal` (JFrame)

## Compilar y ejecutar
```
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```
Para que la conexión a SQLite sea exitosa, agregue el driver JDBC al classpath:
```
java -cp "out:sqlite-jdbc.jar" Main      # Windows: out;sqlite-jdbc.jar
```
Sin el driver, la aplicación funciona y muestra el error de conexión en el área de texto.
