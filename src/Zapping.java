public class Zapping {

    public int calcularClics(int origen, int destino) {
        int distanciaDirecta = Math.abs(origen - destino);
        int distanciaInversa = 99 - distanciaDirecta;

        return Math.min(distanciaDirecta, distanciaInversa);
    }
}