**EJERCICIOS ADICIONALES DE ARRAYS**

41. Una cámara acorazada de alta seguridad está protegida por un panel electrónico de 4x4 celdas. Cada celda muestra un número de **estado** (0, 1 o 2). Para desbloquear la puerta antes de que salte la alarma, el operador debe lograr que todas las celdas del panel **queden en 0** en un máximo de **10 intentos**.

Sin embargo, el circuito del panel está **conectado en cruz:** cada vez que pulsas una coordenada (fila, columna), el sistema altera el valor de **toda esa fila** completa y de **toda esa columna** completa incrementando en +1 de forma cíclica (0 → 1 → 2 → 0) y teniendo en cuenta que la celda donde se cruzan fila y columna sólo cambia una vez.

Si todas las celdas llegan a 0, el jugador gana y se muestra en pantalla el mensaje «**¡ACCESO CONCEDIDO!**»; si se acaban los 10 intentos, pierde «**¡ALARMA ACTIVADA!**».

**EJEMPLO**
```text
== CANDADO MATRICIAL ===

     0 1 2 3 
  +--------  
0 | 0 1 0 0  
1 | 1 1 1 1  
2 | 0 1 0 0  
3 | 0 1 0 0

Intentos restantes: 10  
Introduce fila (0-3): 1  
Introduce columna (0-3): 1

    0 1 2 3  
  +--------  
0 | 0 2 0 0  
1 | 2 2 2 2  
2 | 0 2 0 0  
3 | 0 2 0 0

Intentos restantes: 9  
Introduce fila (0-3): 1  
Introduce columna (0-3): 1

    0 1 2 3  
  +--------  
0 | 0 0 0 0  
1 | 0 0 0 0  
2 | 0 0 0 0  
3 | 0 0 0 0

¡ACCESO CONCEDIDO! Candado abierto en 2 intentos.
```
42. Programa una aplicación en consola para gestionar el inventario de una empresa que dispone de **4 almacenes** y distribuye **5 productos distintos**. Los datos se almacenarán en una matriz de enteros de 4x5. El inventario arranca con **cantidades aleatorias** entre 0 y 50 unidades en cada posición.

La aplicación mostrará un menú de opciones:

1. **Mostrar inventario completo**: Imprime la tabla completa de stock indicando los almacenes y los productos
2. **Consultar stock de un almacén**: Pide un número de almacén, muestra sus unidades por cada producto y el total acumulado en ese almacén.
3. **Consultar stock de un producto**: Pide un código de producto, muestra cuántas unidades hay en cada almacén y el total global de ese producto.
4. **Alertas de stock bajo**: Muestra qué productos (indicando número de almacén y producto) están agotados o en nivel crítico (menos de 5 unidades).
5. **Total por producto**: Calcula y muestra cuántas unidades existen en total de cada producto sumando todos los almacenes.
6. **Almacén más saturado**: Indica qué almacén acumula mayor cantidad total de unidades entre todos sus productos y el total almacenado.
7. T**raspaso entre almacenes**: Solicita un **producto**, un **almacén de origen**, un **almacén de destino** y una **cantidad**. Si las coordenadas son válidas y el almacén de origen dispone de stock suficiente, descuenta la cantidad del origen y la suma en el destino. Recuerda que el almacén de origen y destino no pueden ser el mismo.
8. **Estadísticas**: Muestra el **almacén con mayor carga total**, el **producto más abundante** en la red, el **stock medio** por celda y el porcentaje de ocupación (sobre una capacidad máxima de 50 unidades por celda).

**EJEMPLO**
```text
=== GESTIÓN DE INVENTARIO ===  
1. Mostrar inventario completo  
2. Consultar stock de un almacén  
3. Consultar stock de un producto  
4. Alertas de stock bajo (< 5 uds)  
5. Estadísticas generales  
6. Traspaso entre almacenes  
0. Salir  
Elige opción: 1

        P0   P1   P2   P3   P4  
      +-----------------------  
Alm 0 | 12    3   45   20    0  
Alm 1 | 34   18    9   41   27  
Alm 2 |  4   50   15    8   19  
Alm 3 | 22   11   30    2   44

Elige opción: 2  
Introduce número de almacén (0-3): 0  
-> Almacén 0: P0 (12) | P1 (3) | P2 (45) | P3 (20) | P4 (0)  
-> Total almacenado: 80 unidades.

Elige opción: 3  
Introduce código de producto (0-4): 1  
-> Producto 1: Alm 0 (3) | Alm 1 (18) | Alm 2 (50) | Alm 3 (11)  
-> Total global Producto 1: 82 unidades.

Elige opción: 4  
[ALERTA] Alm 0 - Producto 1: 3 uds.  
[ALERTA] Alm 0 - Producto 4: 0 uds. (AGOTADO)  
[ALERTA] Alm 2 - Producto 0: 4 uds.  
[ALERTA] Alm 3 - Producto 3: 2 uds.

Elige opción: 5

=== ESTADÍSTICAS DE RED ===  
- Almacén más saturado: Almacén 1 (129 uds)  
- Producto más abundante: Producto 4 (90 uds)  
- Media de stock por celda: 20,7 unidades  
- Ocupación global de almacenes: 41,4%

Elige opción: 6  
Producto (0-4): 1  
Almacén origen (0-3): 2  
Almacén destino (0-3): 0  
Cantidad a mover: 15  
-> Traspaso realizado con éxito.

Elige opción: 1

        P0   P1   P2   P3   P4  
      +-----------------------  
Alm 0 | 12   18   45   20    0  
Alm 1 | 34   18    9   41   27  
Alm 2 |  4   35   15    8   19  
Alm 3 | 22   11   30    2   44

Elige opción: 0  
Saliendo del sistema de gestión...
```
43. Una imagen digital en blanco y negro se representa en memoria como una matriz de enteros de 6x6, donde cada celda es un píxel con un valor de brillo entre 0 (negro absoluto) y 255 (blanco absoluto). Programa una aplicación en consola que cargue una imagen y permita aplicarle distintas operaciones de transformación y análisis.

Crea una matriz de 6x6 rellena con valores aleatorios entre 0 y 255 y muéstrala formateada en columnas alineadas.
```text
120   45  210   88   12  250  
 30  190  145   60  200  110  
240   15   95  180   75   40  
 55  130  220   10  165  195  
 80  205   35  140   90  230  
175   25  150  245   50  105
```
Seguidamente, muestra un menú al usuario con las siguientes opciones:

1. **Negativo de la imagen**: Invierte el brillo de todos los píxeles de la matriz, esto es **255 - valorActual**.
2. **Binarización**: Pide al usuario un valor de umbral (0-255). Todo píxel mayor o igual al umbral se convierte en 255, y todo píxel menor se convierte en 0.
3. **Espejo horizontal**: Invierte el orden de las columnas de cada fila (la columna 0 intercambia sus valores con la 5, la 1 con la 4, etc.).
4. **Rotación 90° a la derecha**: Gira la matriz completa 90 grados en sentido horario (la primera fila pasa a ser la última columna).
5. **Suavizado**: Calcula una nueva matriz donde cada píxel interior toma el valor medio entero de sí mismo y sus 8 vecinos colindantes (bloque 3x3). Los píxeles de los bordes mantienen su valor original.
6. **Histograma de brillo**: Cuenta y muestra cuántos píxeles son **oscuros** (0-84), cuántos son **grises medios** (85-170) y cuántos son **claros** (171-255).

**EJEMPLO**
```text
=== PROCESADOR DE IMAGEN (6x6) ===  
1. Negativo  
2. Binarizar (umbral)  
3. Espejo horizontal  
4. Rotar 90° derecha  
5. Filtro de suavizado (3x3)  
6. Histograma de tonos  
0. Salir  
Elige opción: 3

=== RESULTADO: ESPEJO HORIZONTAL ===  
  250   12   88  210   45  120  
  110  200   60  145  190   30  
   40   75  180   95   15  240  
  195  165   10  220  130   55  
  230   90  140   35  205   80  
  105   50  245  150   25  175

Elige opción: 6  
=== HISTOGRAMA ===  
- Oscuros (0-84):    12 píxeles  
- Medios  (85-170):  13 píxeles  
- Claros  (171-255): 11 píxeles

Elige opción: 0
```
44. Programa una simulación de propagación de un incendio sobre un terreno forestal representado como una matriz de 8x8 objetos de tipo Parcela.

**CLASE PARCELA**

Representa una única casilla del terreno y gestiona su propio ciclo de vida. La clase Parcela define los siguientes atributos:

* **tipo** de terreno: árbol (**T**), matorral (**m**), agua (**a**), cortafuegos (**~**) o roca (**^**).
* **estado**: intacta, ardiendo (*****) o calcinada (**#**).
* **combustible**: número de ciclos que tarda en consumirse por completo una vez prende fuego (3 turnos para los árboles, 1 turno para el matorral, y 0 para agua, cortafuegos y roca, que no arden).
* **proximamenteArdiendo**: marca interna inicializada a **false** que indica si la parcela ha recibido fuego en el ciclo actual y debe comenzar a arder al inicio del siguiente.

**Constructor:**

Parcela(): genera aleatoriamente el tipo de terreno de la parcela según las probabilidades definidas (55 % árbol, 20 % matorral, 10 % agua, 10 % cortafuegos, 5 % roca), inicializa su **estado** como Intacta y le asigna su **combustible** correspondiente (3, 1 o 0).

**Métodos**:

1. esCombustible: devuelve **true** si la parcela puede arder (es decir, si es árbol o matorral y aún tiene combustible).
2. estaIntacta: devuelve si la parcela está o no intacta.
3. estaArdiendo: indica si la parcela está ardiendo actualmente.
4. prender(): camba el estado de la parcela a **Ardiendo** si estaba intacta y es combustible.
5. marcarParaArder(): activa una marca interna (boolean) indicando que esta parcela debe comenzar a arder en el siguiente ciclo, evitando que contagie a sus vecinas durante el turno actual.
6. aplicarSiguienteEstado(): comprueba si la parcela está marcada para arder; en caso afirmativo, cambia el estado real a Ardiendo y restablece el flag proximamenteArdiendo.
7. consumirTurno(): Si la parcela está ardiendo, resta **1 punto** a su combustible. Si el combustible llega a 0, cambia su estado a **Calcinada**.
8. toString(): devuelve el carácter que debe pintarse en el mapa según su estado actual (***** si arde, **#** si está calcinada, o el símbolo de su tipo de terreno si sigue intacta).

**CLASE BOSQUE**

Representa el terreno completo mediante una matriz de parcelas y se encarga de dirigir la simulación, desde la caída del rayo hasta el informe final.

**Atributos:**

* **mapa**: matriz bidimensional de tipo Parcela.

**Constructor:**

Bosque(int filas, int columnas): crea la matriz mapa con las dimensiones indicadas y llama al método encargado de poblarla.

**Métodos**:

1. generarEcosistema(): inicializa la matriz bidimensional creando una parcela por cada celda.
2. iniciarIncendio(int fila, int col): comprueba si las coordenadas están dentro del tablero y si esa parcela es combustible. Si lo es, prende fuego a la parcela y devuelve **true**; en caso contrario devuelve **false**.
3. avanzarCiclo(): ejecuta un paso completo de simulación en tres fases:

    1. **Propagación**: recorre las parcelas que ya estaban ardiendo y marca sus 4 vecinas ortogonales (norte, sur, este y oeste) que estén intactas y sean combustibles para que prendan en el siguiente turno.
    2. **Desgaste**: resta 1 turno de combustible a las parcelas que ya estaban ardiendo (pasándolas a calcinadas si su combustible llega a 0).
    3. **Actualización**: recorre todo el tablero y cambia a estado **Ardiendo** todas las parcelas que fueron marcadas en el primer paso, de modo que empiecen a quemarse y a propagar fuego en el siguiente ciclo.

4. contarFocosActivos(): Recorre la matriz y devuelve cuántas parcelas están actualmente **Ardiendo**.
5. crearCortafuegos(int fila, int columna): comprueba que las coordenadas estén dentro de los límites del mapa y, si la parcela elegida está intacta, la transforma en un cortafuegos (**~**) sin combustible.
6. mostrarMapa(): imprime por consola la cabecera de coordenadas (0-7) y el estado visual de cada Parcela de la matriz.
7. mostrarInformeFinal(): recorre la matriz al acabar el incendio para contar parcelas calcinadas, parcelas combustibles salvadas y barreras, mostrando el resumen estadístico.

**CLASE MAIN**

Se encarga exclusivamente de la interacción por teclado y de dirigir el flujo general de la aplicación:

* Solicita al usuario la dimensión del tablero cuadrado (validando que sea un número entero positivo dentro de un rango lógico) y crea el Bosque correspondiente.
* Solicita al usuario las **coordenadas de caída del rayo** hasta que el incendio logre iniciarse sobre una parcela combustible (avisando si impacta en agua, cortafuegos o roca).
* Mientras queden focos activos en el mapa, va mostrando la evolución ciclo a ciclo tras cada confirmación del usuario (permitiendo crear un cortafuegos en cada paso si se implementa la mejora opcional).
* Cuando el fuego se extingue por completo, solicita y muestra el informe ecológico final.

**EJEMPLO**
```text
=== SIMULADOR DE INCENDIO FORESTAL ===  
Introduce el tamaño del bosque cuadrado (4-20): abc  
Error: Debes introducir un número entero válido.  
Introduce el tamaño del bosque cuadrado (4-20): 4

=== INICIO DE LA SIMULACIÓN ===  
Leyenda: [T] Árbol (3t) | [m] Matorral (1t) | [a] Agua | [~] Cortafuegos | [^] Roca | [*] Fuego | [#] Ceniza

    0 1 2 3  
  +--------  
0 | T m a T  
1 | T T ~ ^  
2 | m T T a  
3 | ^ a T m

Introduce fila de impacto del rayo (0-3): 1  
Introduce columna de impacto del rayo (0-3): 2  
Esa parcela no es combustible (Cortafuegos). El rayo no ha prendido.

Introduce fila de impacto del rayo (0-3): 1  
Introduce columna de impacto del rayo (0-3): 0

=== CICLO 1 (Focos activos: 1) ===  
    0 1 2 3  
  +--------  
0 | T m a T  
1 | * T ~ ^  
2 | m T T a  
3 | ^ a T m

Pulsa ENTER para avanzar ciclo...

=== CICLO 2 (Focos activos: 4) ===  
    0 1 2 3  
  +--------  
0 | * m a T  
1 | * * ~ ^  
2 | * T T a  
3 | ^ a T m

Pulsa ENTER para avanzar ciclo...

=== CICLO 3 (Focos activos: 5) ===  
    0 1 2 3  
  +--------  
0 | * * a T  
1 | * * ~ ^  
2 | # * T a  
3 | ^ a T m

Pulsa ENTER para avanzar ciclo...

=== CICLO 4 (Focos activos: 4) ===  
    0 1 2 3  
  +--------  
0 | * # a T  
1 | # * ~ ^  
2 | # * * a  
3 | ^ a T m

Pulsa ENTER para avanzar ciclo...

=== CICLO 5 (Focos activos: 3) ===  
    0 1 2 3  
  +--------  
0 | # # a T  
1 | # # ~ ^  
2 | # * * a  
3 | ^ a * m

Pulsa ENTER para avanzar ciclo...

=== CICLO 6 (Focos activos: 3) ===  
    0 1 2 3  
  +--------  
0 | # # a T  
1 | # # ~ ^  
2 | # # * a  
3 | ^ a * *

Pulsa ENTER para avanzar ciclo...

=== CICLO 7 (Focos activos: 2) ===  
    0 1 2 3  
  +--------  
0 | # # a T  
1 | # # ~ ^  
2 | # # # a  
3 | ^ a * #

Pulsa ENTER para avanzar ciclo...

=== CICLO 8 (Focos activos: 0 - INCENDIO EXTINGUIDO) ===  
    0 1 2 3  
  +--------  
0 | # # a T  
1 | # # ~ ^  
2 | # # # a  
3 | ^ a # #

=== INFORME FINAL DEL ECOSISTEMA ===  
- Duración total del incendio: 8 ciclos  
- Superficie calcinada: 9 parcelas (56,3%)  
- Bosque intacto: 1 parcela combustible salvada  
- Barreras naturales y artificiales (Agua/Cortafuegos/Roca): 6 parcelas
```