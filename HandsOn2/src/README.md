# Simple Linear Regression (SLR) — Caso Benetton

Implementación orientada a objetos en Java del modelo matemático de análisis predictivo **Simple Linear Regression (SLR)** mediante el método de **Mínimos Cuadrados Ordinarios (OLS)**, aplicado al conjunto de datos del Caso Benetton (columnas `Advertising` y `Sales`).

## Estructura del Proyecto

```text
├── README.md
└── src/
    ├── DataPoint.java              # Encapsula cada par ordenado (x, y)
    ├── DiscreteMaths.java          # Operaciones de sumatoria para OLS
    ├── SimpleLinearRegression.java # Cálculo de β₀, β₁ y predicciones (ŷ)
    └── BenettonSLRApp.java         # Punto de entrada y evaluación del Caso Benetton
```

## Modelo Matemático

La recta de regresión se define como:

$$\hat{y} = \beta_0 + \beta_1 x + \varepsilon$$

Donde los parámetros óptimos se obtienen mediante:

$$\beta_1 = \frac{n\sum (x_i y_i) - (\sum x_i)(\sum y_i)}{n\sum (x_i^2) - (\sum x_i)^2}$$

$$\beta_0 = \frac{\sum y_i - \beta_1 \sum x_i}{n}$$

## Requisitos

- **Java Development Kit (JDK):** Versión 11 o superior.

## Compilación y Ejecución

Desde la raíz de esta carpeta, abre una terminal y ejecuta los siguientes comandos:

1. **Compilar los archivos fuente:**
   ```bash
   javac -d bin src/*.java
   ```

2. **Ejecutar la aplicación:**
   ```bash
   java -cp bin BenettonSLRApp
   ```

## Resultados del Caso Benetton

Utilizando las $n = 9$ observaciones de las columnas **Advertising** ($x$) y **Sales** ($y$) en millones de euros:

| Parámetro | Valor Calculado | Interpretación |
| :--- | :---: | :--- |
| **$\beta_0$ (Intercepto)** | `167.682949` | Ventas base estimadas cuando la inversión en publicidad es $0$. |
| **$\beta_1$ (Pendiente)** | `23.422786` | Incremento estimado en ventas por cada millón de euros adicional invertido en publicidad. |

**Ecuación resultante:**
```text
ŷ = 167.6829 + 23.4228x
```

### Salida esperada en consola

```text
====================================================
   SIMPLE LINEAR REGRESSION - CASO BENETTON
====================================================
Beta 0 (Intercepto): 167.682949
Beta 1 (Pendiente):  23.422786
Modelo Predictivo:   ŷ = 167.6829 + 23.4228x
----------------------------------------------------
Predicciones de Ventas (Sales):
  Advertising =  20.0 M€  -->  Sales (ŷ) =  636.14 M€
  Advertising =  40.0 M€  -->  Sales (ŷ) = 1104.59 M€
  Advertising =  60.0 M€  -->  Sales (ŷ) = 1573.05 M€
====================================================
```