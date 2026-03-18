public class Main {
    public static void main(String[] args) {
        Carta[] cartas = {
            /*
                Aqui se cean 6 cartas asignandoles el valor y el palo
                se guardan en un arreglo de tipo Carta
            */
            new Carta(1, Carta.palos.PICAS),
            new Carta(10, Carta.palos.CORAZONES),
            new Carta(11, Carta.palos.DIAMANTES),
            new Carta(7, Carta.palos.TREBOL),
            new Carta(12, Carta.palos.CORAZONES),
            new Carta(13, Carta.palos.PICAS)
        };
        //estas son las coordenadas inciales donde se empezara  a realizar el
        //calculo de las posiciones
        int xInicial = 150;
        int yInicial = 100;

        int contador= 0;
        for(int fila= 0;fila< 2;fila++){
            for(int col= 0;col< 3;col++){
                int posX= xInicial+ (col* 250);
                int posY= yInicial+ (fila* 250);
                Visualizador.dibujarFondo(new Posicion(posX, posY));
                contador++;
            }
        }

       
        contador= 0;
        for(int fila= 0;fila< 2; fila++){
            for(int col= 0;col< 3;col++){
                int posX= xInicial+ (col * 250);
                int posY= yInicial+ (fila * 250);
                Visualizador.carta(cartas[contador],new Posicion(posX, posY));
                contador++;
            }
        }
    }
}