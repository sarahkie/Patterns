package CommandPatternBeispiel;
//Das Command Pattern (Befehlsmuster) ist wie eine Fernbedienung mit programmierbaren Tasten.
//Der geniale Trick dabei: Der Sender (die Fernbedienung) muss überhaupt nicht wissen, wie ein Gerät
// funktioniert. Er drückt einfach nur einen Knopf. Im Knopf ist ein konkreter Befehl („Schalte Licht an“
// oder „Fahr die Jalousie runter“) eingespeichert, der genau weiß, welches Gerät er ansprechen muss.
//Das löst ein großes Problem: Sender und Empfänger werden komplett voneinander entkoppelt.

/*
Die 4 Hauptakteure beim Command Pattern
    Command (Das Interface): Hat meistens nur eine Methode wie execute().
    Concrete Command (Der konkrete Befehl): Implementiert das Interface, kennt das eigentliche Gerät
    und ruft dort die passende Methode auf (z. B. LichtAnBefehl ruft lampe.einschalten() auf).
    Receiver (Das Gerät): Die eigentliche Logik (z. B. Lampe, Fernseher, Garage).
    Invoker (Der Auslöser / Die Fernbedienung): Speichert die Befehle auf Tasten und führt sie aus,
    wenn man drückt.
 */

public class Main {
    public static void main(String[] args) {

    }
}
