public class LogicaCaja {


    private int[] denominaciones = {
            100000, 50000, 20000, 10000, 5000,
            2000, 1000, 500, 200, 100, 50
    };

    private String[] tipo = {
            "Billete", "Billete", "Billete", "Billete", "Billete",
            "Billete", "Billete", "Moneda", "Moneda", "Moneda", "Moneda"
    };

    private int[] existencias = new int[denominaciones.length];
    private int[] usadas = new int[denominaciones.length];

    
    public int[] getDenominaciones() {
        return denominaciones;
    }

    public String[] getTipo() {
        return tipo;
    }

    public int[] getUsadas() {
        return usadas;
    }

    // REGISTRAR EXISTENCIA

    public void registrarExistencia(int indice, int cantidad) {
        existencias[indice] = cantidad;
    }

    // VALIDAR NUMERO POSITIVO

    public boolean esNumeroValido(String texto) {
        return texto.matches("\\d+");
    }

    // CALCULAR DEVUELTA

    public boolean calcularDevuelta(int valor) {

        // Reiniciar arreglo usadas
        for (int i = 0; i < usadas.length; i++) {
            usadas[i] = 0;
        }

        for (int i = 0; i < denominaciones.length; i++) {

            while (valor >= denominaciones[i] && existencias[i] > 0) {
                valor -= denominaciones[i];
                existencias[i]--;
                usadas[i]++;
            }
        }

        // Si al final queda valor pendiente, no se pudo devolver exacto
        return valor == 0;
    }
}