public class Carta {
        public enum palos{
        CORAZONES, DIAMANTES, TREBOL, PICAS
    }
    private int valor;
    private palos palo;

    //constructor de la clase carta
    //sus parametros son el valor y el palo
    public Carta(int valor, palos palo) {
        this.valor= valor;
        this.palo= palo;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public palos getPalo() {
        return palo;
    }

    public void setPalo(palos palo) {
        this.palo = palo;
    }

    public String toString() {
        switch (valor) {
            case 1:
                return "Carta: A de " + palo;
            case 11:
                return "Carta: J de " + palo;
            case 12:
                return "Carta: Q de " + palo;
            case 13:
                return "Carta: K de " + palo;
            default:
                return "Carta: " + valor + " de " + palo;
        }
    }
}
