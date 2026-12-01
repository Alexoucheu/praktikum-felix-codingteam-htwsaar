
**Feedback erhalten von:**

`Andreas Schaffhauser`

## Ihre Reflexion

```Ich habe gelernt, wie sinnvoll die Vorbereitung eines Programmes mit einem Flussdiagramm und Vorcode ist. Das ist auch das erste Mal, dass ich Testgetrieben entwickelt habe. Die Aufgabe hat mir gezeigt wie praktisch Testfunktionen sind, da man sie einfach anwenden kann und bei diesem Taschenrechner z.B. nicht für jede Funktion eine eigene Testfunktion braucht.
Da ich aber bis jetzt nur sehr einfache Programme wie diesen Taschenrechner geschrieben habe, fällt es mir schwer wirklich erst die Testfunktion und dann die eigentliche Funktion zu schreiben. Teilweise weiß ich nicht wirklich genau, wie ich die Testfunktion schreiben soll, ohne die eigentliche Funktion geschrieben zu haben.

Zu Aufgabe 2:
	String[] woerter = new String[5];
	
	woerter[0] = "eins";
	woerter[1] = "zwei";
	woerter[2] = "drei";
	woerter[3] = "vier";
	woerter[4] = "fünf";
	
	for (int i = 4; i >= 0; i--) {
		System.out.println(woerter[i]);
	}
	
	int cnt = 0;
	while (cnt <= 4) {
		System.out.println(woerter[cnt]);
		cnt ++;
	}
	
Diese Aufgabe hat für mich bestätigt, wie man die Reihenfolge der Ausgabe dank des Index verändern kann. Indem man in der for-Schleife den Wert von i bei der Initialisierung auf den ersten oder letzten Index des Arrays setzt und entsprechend das Limit und die In- bzw. Dekrementation anpasst, kann man die Richtung des Durchlaufs des Arrays bestimmen.

Um den Durchlauf der for-Schleife in diesem Beispiel zu ändern müssten man folgendes schreiben:
for (int i = 0; i <= 4; i++) {
	System.out.println(woerter[i]);
}
	
Für die while-Schleife würde man folgendes schreiben:
int cnt = 4;
while (cnt >= 0) {
	System.out.println(woerter[cnt]);
	cnt --;
}


Während des Reviews habe ich gelernt, dass die Verwendung von break und continue nicht so schön ist und man die Schleife i.d.R. so schreiben sollte, dass die Kriterien für break und continue im Schleifenkopf enthalten sind.
Zudem hat sich bestätigt, dass bei zwei nested for-Schleifen ein break nur die innere Schleife beendet und nicht die äußere.

```