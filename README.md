# Sistema de despacho de traslados (BestEffort)

Trabajo práctico de Algoritmos y Estructuras de Datos (FCEN - UBA).

Implementación en Java de un sistema para registrar y despachar traslados entre ciudades respetando cotas estrictas de complejidad temporal. El sistema permite despachar lotes priorizando tanto los traslados más redituables como los más antiguos, y consultar en tiempo constante métricas acumuladas y las ciudades con mayor ganancia, pérdida o superávit.

Para evitar recorridos lineales al desencolar bajo distintos criterios, los traslados pendientes se mantienen en dos *heaps* sincronizados mediante referencias cruzadas de posiciones (uno ordenado por ganancia neta y otro por antigüedad), logrando $O(\log |T|)$ por inserción o despacho. El seguimiento del superávit por ciudad se resuelve con un tercer heap indexado por ciudad ($O(\log |C|)$ al actualizar y $O(1)$ al consultar el máximo).

## Organización

- `tp2/src/main/java/aed/`: implementación principal (`BestEffort`), cola de prioridad genérica (`Heap`) y clases del dominio (`InfoTraslados`, `InfoCiudades`, `Traslado`, `Ciudad`).
- `tp2/src/test/java/aed/`: tests unitarios en JUnit para las operaciones del heap, manejo de empates y casos borde del sistema.
- `tp2/pom.xml`: configuración del proyecto Maven.
