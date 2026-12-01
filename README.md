# AppCalculos

Práctica U4_5 / U4_6 / U4_7 de DevOps (Unidad 4: CI/CD): integración **Maven + Git + Jenkins**.

- `PrimerProgramaMaven/`: proyecto Maven en Java con la clase `Calculos`
  (sumatoria, promedio, elementos que exceden un límite, arreglo invertido y valores absolutos),
  la clase main `PrimerProgramaMaven` y 15 pruebas unitarias JUnit 5 (`CalculosTest`).
- `Jenkinsfile`: pipeline (Descarga → Compilación → Prueba → Empaquetado) que se dispara con el webhook de GitHub.

## Compilar y probar

```
mvn -f PrimerProgramaMaven/pom.xml clean package
java -jar PrimerProgramaMaven/target/PrimerProgramaMaven-1.0-SNAPSHOT.jar
```
