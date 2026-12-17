# Plan de Desarrollo — Zipacná, the Mountain Eater

> Checklist viva del boss. Marca `[x]` conforme se completa cada paso.
> Última actualización: 2026-12-15

## Estado actual
**Fase:** 1 — Modelado en Blockbench (blockout v4: corrige huecos flotantes y patas invertidas de v3; pendiente revisión del usuario)
**Siguiente paso:** el usuario revisa el blockout v4 en Blockbench.

### v4 — diagnóstico y corrección de los problemas reportados
El usuario reportó, viendo v3 en Blockbench: bloques flotando sin tocarse, patas "al revés", y patas que no salen bien de abajo del torso. Se generó la geometría con un script (no a mano) que valida programáticamente que cada pieza toque a su vecina antes de guardar el archivo. Encontré y corregí:

1. **Patas al revés (bug real):** las garras de las 4 patas estaban colocadas en el borde del pie que mira **hacia el cuerpo**, no hacia afuera — los pies "miraban" hacia adentro en vez de hacia adelante. Corregido: ahora las garras de las patas delanteras apuntan hacia +Z (adelante, lejos del cuerpo) y las de las traseras también apuntan hacia +Z (hacia la cabeza, como un cuadrúpedo parado normal), no hacia la cola.
2. **Bloques flotando (bug real):** el torso tenía 3 capas (base/mid/up) con límites en Z que no coincidían entre sí, dejando tramos sin soporte; los picos de la espalda se apoyaban sobre esos tramos vacíos. Corregido: el torso ahora es base (y18-34) + capa superior (y34 a 48-60 según el segmento) + una **cresta continua** (y48-70) que corre sin cortes a lo largo del lomo — los picos (que arrancan en y=70) siempre caen sobre piedra sólida, nunca sobre aire.
3. **Patas no "salen de abajo":** se metieron los muslos más adentro del contorno del torso (antes sobresalían 2-4 unidades del borde de la base) para que se vean emergiendo de debajo del cuerpo, no pegadas a los costados.
4. **Validación automática:** el script revisa 15 pares de piezas que deben tocarse (torso-cuello, cuello-cabeza, cabeza-mandíbulas, torso-picos, torso-patas, cadena de cola) y confirma matemáticamente que ninguna tiene hueco antes de generar el archivo. Las 4 regiones de textura (piedra/obsidiana/hueso/ojo) también se separaron con más margen para que no se pisen entre sí.

Jerarquía y conteo de huesos/cubos sin cambios respecto a v3 (17 huesos, 82 cubos). Medidas: 4.31 bloques ancho × 6.62 alto × 19.25 largo (prácticamente igual a v3).

> El texturizado fino cubo-por-cubo en Blockbench, y el ajuste de proporciones generales respecto a `Gemini_Generated_Image (1).png`, siguen pendientes de tu revisión visual — yo no puedo ver el render de Blockbench, solo garantizar la geometría y adyacencias por cálculo.

### Medidas del blockout v3 (bounding box real, 80 cubos en 17 huesos)
- Ancho (X): 4.5 bloques (-36 a 36)
- Alto (Y): 6.62 bloques (0 a 106)
- Largo (Z): 19.38 bloques (-150 a 160) — punta de cola a punta de mandíbula inferior

**Nota:** el largo subió de 16.25 a 19.38 bloques respecto a v2. Viene de dos cosas nuevas pedidas en este ajuste: la mandíbula inferior sobresaliendo hacia adelante del cráneo (underbite) y el 4° segmento de cola. Si se ve demasiado largo en Blockbench, se puede recortar la mandíbula o acortar la cola sin tocar el resto.

### Cambios de jerarquía en v3 (justificados por el pedido de "mandíbula superior e inferior como huesos separados" y "cola en 3-4 segmentos")
- Se agregó el hueso `jaw_upper` (hijo de `head`): antes la mandíbula superior era parte del cráneo; ahora es un hueso independiente, igual que `jaw` (inferior).
- Se agregó `tail_segment_4` (hijo de `tail_segment_3`): la cola pasó de 3 a 4 segmentos.

```
root
└── body
    ├── neck
    │   └── head
    │       ├── jaw_upper  (nuevo — hocico/mandíbula superior, con dientes)
    │       └── jaw        (mandíbula inferior, sobresale hacia adelante, con dientes)
    ├── spikes_neck   (8 cubos: 3 picos escalonados de 2-3 cubos c/u, con inclinación)
    ├── spikes_mid    (8 cubos: 3 picos escalonados)
    ├── spikes_tail   (5 cubos: 2 picos escalonados)
    ├── leg_front_left / leg_front_right   (muslo + antebrazo + pie + 3 garras c/u)
    ├── leg_back_left / leg_back_right     (muslo + pantorrilla + pie + 3 garras c/u, notablemente más grandes)
    └── tail_segment_1 → tail_segment_2 → tail_segment_3 → tail_segment_4 (nuevo)
```

---

## Decisiones de diseño confirmadas

- **Escala objetivo:** ~12–16 bloques de largo × 6–8 bloques de alto.
- **Picos de espalda:** 3–5 huesos regionales (`spikes_neck`, `spikes_mid`, `spikes_tail`, etc.), nunca un hueso por pico.
- **Vegetación/musgo:** textura pintada, no geometría 3D.
- **Ojo:** cubo emisivo fijo, sin hueso propio (a menos que se decida animar parpadeo más adelante).
- **Roar vs. Lluvia de Obsidiana:** son dos cosas distintas.
  - `animation.zipacna.roar` solo abre la mandíbula.
  - La lógica de disparo de obsidiana vive en Java, disparada en un tiempo/keyframe fijo durante o después del roar — no acoplar el ataque a la animación.
- **Hitbox de stun:** una sola zona combinada para el tren trasero (ambas patas traseras juntas), no una por pata.
- **Tail Sweep:** una sola dirección de giro por ahora. Si se necesita la otra, se duplica/espeja la animación en Blockbench, no en código.
- **Vultures:** se invocan una sola vez por umbral (75% / 50% / 25% HP), sin reaparición.
- **Interaction Entities (hitboxes):** empezar solo con cabeza (crítico) y tren trasero (tanque/stun). Cola y picos se agregan después solo si hace falta.
- **Nombres de animaciones faltantes:** los propone Claude siguiendo el patrón `animation.zipacna.X`; el usuario los revisa antes de animar en Blockbench.
- **Regla "8GB RAM / M1 Optimization"**: viene de CLAUDE.md del proyecto, no de una limitación de GeckoLib. Pendiente de validar si sigue siendo un objetivo real de hardware antes de usarla para justificar decisiones técnicas (ver Fase 0, tarea abierta).

### Jerarquía de huesos (confirmada)

```
root
└── body
    ├── neck
    │   └── head
    │       └── jaw
    ├── spikes_neck   (grupo regional)
    ├── spikes_mid    (grupo regional)
    ├── spikes_tail   (grupo regional)
    ├── leg_front_left
    ├── leg_front_right
    ├── leg_back_left   (pivote centrado en cadera — crítico para Stomp)
    ├── leg_back_right  (pivote centrado en cadera — crítico para Stomp)
    └── tail_segment_1
        └── tail_segment_2
            └── tail_segment_3
```

---

## Fase 0 — Diseño y especificación
- [x] Analizar imágenes de referencia y silueta
- [x] Proponer jerarquía de huesos
- [x] Estimar cantidad de cubos (~70–110)
- [x] Listar animaciones necesarias
- [x] Resolver ambigüedades con el usuario (10 preguntas respondidas)
- [ ] Validar si la regla de "8GB RAM / M1 target" de CLAUDE.md sigue aplicando tal cual, o si hay que ajustarla
- [ ] Confirmar lista final de nombres de animación (ver tabla abajo) antes de pasar a Blockbench

### Animaciones — propuesta de nombres (pendiente de revisión del usuario)

| Nombre | Estado | Descripción |
|---|---|---|
| `animation.zipacna.idle` | confirmado (doc original) | Respiración, cuerpo sube/baja 0.5 bloques |
| `animation.zipacna.walk` | confirmado (doc original) | Ciclo de caminata pesada |
| `animation.zipacna.stomp` | confirmado (doc original) | Elevación + golpe delantero (Martillo de Piedra) |
| `animation.zipacna.roar` | confirmado (doc original) | Solo abre mandíbula; dispara obsidiana vía código en keyframe fijo |
| `animation.zipacna.stun` | confirmado (doc original) | Cabeza baja, vulnerable |
| `animation.zipacna.tail_sweep` | propuesto, falta validar | Giro de cola 180°, una sola dirección |
| `animation.zipacna.spike_vibrate` | propuesto, falta validar | Picos vibrando antes/durante Lluvia de Obsidiana |
| `animation.zipacna.death` | propuesto, falta validar | Colapso, previo al drop de Corazón de la Tierra |
| `animation.zipacna.spawn` (opcional) | propuesto, falta validar | Entrada cinemática, si aplica |

---

## Fase 1 — Modelado en Blockbench
- [x] Crear modelo base (blockout) con la escala objetivo (~14.4 bloques de largo, ~8 bloques de alto)
- [x] Modelar `body`, `neck`, `head`, `jaw` (cubos de bloqueo, sin detalle final)
- [x] Modelar las 4 patas con pivotes centrados en la cadera (especial atención a las traseras)
- [x] Modelar cola en 3 segmentos (cadena jerárquica)
- [x] Modelar picos de espalda agrupados en 3 huesos regionales (`spikes_neck`, `spikes_mid`, `spikes_tail`), ahora como muchos picos pequeños y finos en vez de columnas grandes
- [x] Modelar/colocar ojo emisivo (cubo fijo, sin hueso propio)
- [x] v2: torso bajado y alargado, cabeza ancha/achatada con mandíbula separada, patas traseras engrosadas
- [x] v3: torso escalonado con volumen tallado (ya no cajas lisas), patas de 3 segmentos + base + garras, cabeza con cresta sobre los ojos + mandíbula superior e inferior separadas + dientes + ojo grande hundido, picos escalonados (2-3 cubos, con inclinación) en vez de columnas, cuello más grueso y corto, cola en 4 segmentos con espina final
- [x] Textura base generada: piedra gris 256×256 (`textures/entity/zipacna.png`) + capa emisiva turquesa para runas y ojo (`textures/entity/zipacna_emissive.png`)
- [ ] **Revisión del usuario en Blockbench** del blockout v3 + textura (proporciones, pivotes, silueta, lectura de la textura sobre los cubos) ⟵ estamos aquí
- [ ] Ajustar geometría/UVs según feedback
- [ ] Afinar UVs cubo por cubo en Blockbench (actualmente reutilizan 4 regiones compartidas: piedra, obsidiana, hueso, ojo — ver abajo)
- [ ] Pulir geo JSON final para GeckoLib (post-ajustes)

> Archivo de geometría: `src/main/resources/assets/tamal-mod/geo/entity/zipacna.geo.json`
> Texturas: `src/main/resources/assets/tamal-mod/textures/entity/zipacna.png` (difusa) y `zipacna_emissive.png` (capa emisiva, RGBA, transparente salvo runas y ojo)
> Sin animaciones todavía — cubos, jerarquía y texturas únicamente, tal como se acordó.

### Cómo están mapeadas las UVs (box-UV compartido, no unwrap único por cubo)
Para que la textura de 256×256 funcione sin pintar cada cubo a mano, se definieron 4 regiones reutilizadas por todos los cubos según su material:
- `uv [0,0]` — **piedra** (torso, cuello, cráneo, cresta, hocico, mandíbulas, muslos/patas/pies): toda la zona segura hasta (204,76) está rellena de ruido de piedra gris con grietas.
- `uv [205,0]` — **obsidiana** (todos los cubos de los picos de espalda y la espina de cola): parche oscuro casi negro con destellos turquesa tenues.
- `uv [0,90]` — **hueso/marfil** (dientes superiores e inferiores, garras): parche color hueso.
- `uv [50,90]` — **ojo** (los dos cubos de ojo): iris turquesa brillante con pupila en forma de rendija, sobre fondo de cuenca oscura.

Esto es un atajo intencional: como todos los cubos de piedra comparten el mismo origen UV, cualquier tamaño de cubo cae dentro de la zona de piedra sin salirse del canvas. Es el punto de partida correcto para previsualizar, pero **el UV por cara fino (para que las runas caigan donde se ven bien en cada cubo) se hace después, a mano, en Blockbench** — eso no se puede resolver bien sin ver el modelo texturizado en vivo.

## Fase 2 — Animación en Blockbench
- [ ] `idle`
- [ ] `walk`
- [ ] `stomp`
- [ ] `roar` (solo mandíbula)
- [ ] `stun`
- [ ] `tail_sweep`
- [ ] `spike_vibrate`
- [ ] `death`
- [ ] (opcional) `spawn`
- [ ] Exportar animation JSON para GeckoLib

## Fase 3 — Entidad base (Java)
- [ ] Clase `ZipacnaEntity` extendiendo `LivingEntity`
- [ ] Registro de entidad, atributos (vida, velocidad, tamaño de hitbox base)
- [ ] Integración GeckoLib (controller de animaciones, estados idle/walk)
- [ ] Boss bar
- [ ] Registro del renderer en `TamalModClient`

## Fase 4 — Interaction Entities (hitboxes)
- [ ] Hitbox de cabeza (crítico, 3× daño)
- [ ] Hitbox combinada de tren trasero (tanque + trigger de stun)
- [ ] Lógica de stun: umbral de daño en tren trasero → baja cabeza 5s (`animation.zipacna.stun`)
- [ ] Limpieza automática de las Interaction Entities al morir/despawnear el boss

## Fase 5 — Ataques
- [ ] Sonic Roar / Martillo de Piedra (stomp): push vectorial + partículas, sin física pesada
- [ ] Lluvia de Obsidiana: AOE, picos temporales, disparo de código ligado a keyframe de `roar`
- [ ] Coletazo de Barrido: hitbox de barrido en arco durante `tail_sweep`, daño medio + knockback alto
- [ ] IA de distancia: proyectil/carga si está lejos, pisotón/giro si está cerca

## Fase 6 — Fases y boss bar
- [ ] Spawn de Maya Vultures al 75% HP (una vez, sin reaparición)
- [ ] Spawn de Maya Vultures al 50% HP
- [ ] Spawn de Maya Vultures al 25% HP
- [ ] `MayaVultureEntity` (hereda de `PhantomEntity`, IA de hostigamiento a baja altura)
- [ ] Muerte: animación `death` + drop de "Corazón de la Tierra" (ítem Jade)

## Fase 7 — Optimización y pulido (M1 / 8GB)
- [ ] Revisar envío de partículas solo a jugadores cercanos
- [ ] Revisar que AOE use vectores/áreas, no physics por entidad
- [ ] Medir MSPT con el boss activo
- [ ] Confirmar limpieza de entidades temporales en todos los caminos de salida (muerte, despawn, fin de combate)

## Fase 8 — Pruebas finales
- [ ] Probar las 3 fases de HP y spawns de vultures
- [ ] Probar los 3 ataques individualmente
- [ ] Probar stun y recuperación
- [ ] Probar muerte y drop del ítem
- [ ] Revisión general de rendimiento en cliente dev

---

## Notas abiertas / pendientes de decisión futura
- Granularidad final de hitboxes de cola/picos: solo si Fase 4 resulta insuficiente.
- Posible hueso de ojo si se decide animar parpadeo (no planeado por ahora).
