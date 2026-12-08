
**Feedback erhalten von:**

`Andreas Schaffhauser`

## Ihre Reflexion

```
Während des Reviews wurden meherere Verbesserungsvorschläge für unser Programm gemacht.
In unserem Programm haben wir den Counter in der Methode size() immer neu berechnet, anstatt ihn in einer privaten Variable dauerhaft zu speichern. Dadurch könnte es bei einem Array mit milliarden an Elementen Performanceprobleme geben.
In unserer Klasse StringArrayList haben wir, um den Index zu überprüfen, am Anfang jeder Methode if (index >= 0 && index <= myArrayList.size()) geschrieben. Um das Programm lesbarer und verständlicher zu machen, ist es sinnvoll diese Überprüfung in einer Methode zu verpacken, z.B. boolean isValidIndex (die dementsprechend true oder false zurückgibt), und die man zu Beginn der Funktion mit if (isValidIndex) aufruft.

Beim Aufruf von wrapper.indexOf("Lesen") bekommt man 0 zurück, obwohl es auch ein zweites Element "Lesen" am Index 2 gibt. Das bestätigt für mich die Funktionweise von indexOf, die immer nur den ersten Index des gesuchten Elements zurückgibt, unabhängig davon wie oft das Element vorkommt.

```