public class Visualizador {

    /*
        Este metodose encarga de dibujar los rectangulos para formar el cuerpo\
        de la carta, como el fondo del canvas es blanco, primero dibuja un 
        rectangulo negro, despues uno blanco pero de menor tamaño encima de 
        este, el negro funciona para delimitar visualmente la carta
    */
    public static void dibujarFondo(Posicion p) {
        int x= p.getX();
        int y= p.getY();
        
        Rectangle borde= new Rectangle();
        borde.changeSize(180, 120);
        borde.changeColor("black");
        borde.moveHorizontal(x- 20);
        borde.moveVertical(y- 20);
        borde.makeVisible();

        Rectangle fondo= new Rectangle();
        fondo.changeSize(174, 114);
        fondo.changeColor("white");
        fondo.moveHorizontal(x+3 - 20);
        fondo.moveVertical(y+3 - 20);
        fondo.makeVisible();
    }

    
    public static void carta(Carta c, Posicion p) {
        //el metodo getCanva directo de la clase canvas crea la ventana de dibujo
        Canvas canvas= Canvas.getCanvas();
        int x= p.getX();
        int y= p.getY();

        String texto;
        int valor= c.getValor();
        switch (valor) {
            case 1:  texto= "A"; 
                break;
            case 11: texto= "J"; 
                break;
            case 12: texto= "Q"; 
                break;
            case 13: texto= "K"; 
                break;
            default: texto= String.valueOf(valor); 
                break;
        }
        //las siguientes dos lineas situan el texto en la carta, arriba a la izquierda
        //y abajo a la derecha
        canvas.setForegroundColor("black");
        canvas.drawText(texto,x + 15,y + 30);
        //en caso de que sea el numero 10, al tener mayor espacio por ser 2 valores
        //que los otros valores y letras, se hace un ajuste para su posicion
        int ajusteX= texto.equals("10") ? 35 : 25;
        canvas.drawText(texto,x+ 120 - ajusteX,y+ 180 - 15);

        int centroX= x + 35; 
        int centroY= y + 65;
        /*
            La siguiente parte del codigo se encarga de dibujar y situar
            los palos en las cartas, para ello se obtiene el valor del enum
            de palos definido en la clase Carta, segun sea el caso, dibuja
            la respectiva figura, los metodos fueron implementados en la
            clase Canvas
        */
        switch(c.getPalo()){
            case CORAZONES: canvas.dibujarCorazon(centroX, centroY); 
                break;
            case DIAMANTES: canvas.dibujarDiamante(centroX, centroY); 
                break;
            case TREBOL:    canvas.dibujarTrebol(centroX, centroY); 
                break;
            case PICAS:     canvas.dibujarPica(centroX, centroY);
                break;
        }
    }
}