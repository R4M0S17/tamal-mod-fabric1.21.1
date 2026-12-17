1. Comportamiento General: "El Tanque Inamovible"
   Zipacná no debe ser un boss que persiga al jugador como un zombie. Es una montaña. Se mueve lento, pero sus ataques cubren áreas masivas.
   IA de Distancia: Si el jugador está lejos, usa proyectiles o carga. Si está cerca, usa pisotones y giros.
   Estado de Aturdimiento (Stun): Cuando le bajas cierta vida a las patas, baja la cabeza. Blockbench Tip: Necesitas que el hueso del cuello sea lo suficientemente largo para que la cabeza toque el suelo.

2. Definición de Ataques y Requisitos de Modelado
   A. "El Martillo de Piedra" (Frontal Stomp)
   El Ataque: Se levanta sobre sus patas traseras y golpea el suelo con las delanteras, creando una onda de choque.
   Comportamiento: Inflige mucho daño de área y empuja (knockback).
   Requisito en Blockbench: Los pivotes de las patas traseras deben estar muy bien centrados en la parte superior para aguantar el peso de la rotación del cuerpo hacia arriba sin que los bloques se atraviesen entre sí (z-fighting).
   B. "Lluvia de Obsidiana" (Back Artillery)
   El Ataque: Zipacná ruge y los picos de obsidiana de su espalda "vibran" y disparan fragmentos al cielo que caen sobre los jugadores.
   Comportamiento: Obliga al jugador a dejar de apuntar con el arco para esquivar círculos de daño en el suelo.
   Requisito en Blockbench: Los picos de la espalda no deben ser parte del bloque del cuerpo. Deben ser huesos independientes (Bones) para que puedas animarlos vibrando o subiendo y bajando mientras el resto del cuerpo está quieto.
   C. "Coletazo de Barrido" (Tail Sweep)
   El Ataque: Un giro de 180 grados con la cola para limpiar a los jugadores que intentan atacarlo por detrás.
   Comportamiento: Daño medio pero mucho empuje.
   Requisito en Blockbench: Aquí es donde entra la cadena de 3 segmentos que mencionamos. Si la cola es un solo bloque rígido, el ataque se verá "tieso". Con 3 segmentos, puedes crear una curva orgánica de látigo.

3. Estados de Animación (GeckoLib States)
   Para que Claude programe la IA después, tú debes preparar estas animaciones con estos nombres exactos en Blockbench:
   Animación
   Descripción Técnica
   animation.zipacna.idle
   Movimiento sutil de respiración. El cuerpo sube y baja 0.5 bloques.
   animation.zipacna.walk
   Ciclo de caminata pesado. Cada paso debe sacudir la "cámara" (vía código).
   animation.zipacna.stomp
   La elevación para el ataque frontal.
   animation.zipacna.roar
   La cabeza se eleva, la mandíbula se abre (necesitas hueso en la mandíbula inferior).
   animation.zipacna.stun
   Animación de fatiga. La cabeza queda baja y vulnerable.

4. Estética Maya: El "Brillo de Carga"
   Una idea muy pro: Cuando Zipacná va a lanzar la Lluvia de Obsidiana, las runas turquesas de su cuerpo deberían parpadear más rápido.
   Tip de Textura: Deja las runas en una capa separada o usa colores muy saturados. En GeckoLib, podemos programar que el brillo (emissive layer) aumente su intensidad según el ataque.
