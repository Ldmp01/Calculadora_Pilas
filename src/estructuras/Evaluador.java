package estructuras;

import modelo.Pila;

public class Evaluador {

    // Constructor
    public Evaluador() {
    }

    private int obtenerPrioridad(String operador) {
        switch (operador) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 2;
            default:
                return -1;
        }
    }

    public String convertir(String expresion) {
        String resultado = "";
        Pila pilaOperadores = new Pila();

        for (int i = 0; i < expresion.length(); i++) {
            String simbolo = expresion.substring(i, i + 1);

            if (simbolo.equals(" ")) {
                continue;
            }

            switch (simbolo) {
                case "(":
                    pilaOperadores.ingresar(simbolo);
                    break;

                case ")":
                    while (pilaOperadores.estaVacia() == false && pilaOperadores.visualizarTop().equals("(") == false) {
                        resultado = resultado + pilaOperadores.extraer() + " ";
                    }
                    pilaOperadores.extraer();
                    break;

                case "+":
                case "-":
                case "*":
                case "/":
                    while (pilaOperadores.estaVacia() == false && obtenerPrioridad(simbolo) <= obtenerPrioridad(pilaOperadores.visualizarTop())) {
                        resultado = resultado + pilaOperadores.extraer() + " ";
                    }
                    pilaOperadores.ingresar(simbolo);
                    break;

                default:
                    String numeroCompleto = "";

                    while (i < expresion.length()) {
                        String siguienteSimbolo = expresion.substring(i, i + 1);

                        if (siguienteSimbolo.equals(" ") || siguienteSimbolo.equals("(") || siguienteSimbolo.equals(")") ||
                                siguienteSimbolo.equals("+") || siguienteSimbolo.equals("-") || siguienteSimbolo.equals("*") || siguienteSimbolo.equals("/")) {
                            break;
                        }

                        numeroCompleto = numeroCompleto + siguienteSimbolo;
                        i++;
                    }

                    resultado = resultado + numeroCompleto + " ";
                    i--;
                    break;
            }
        }

        while (pilaOperadores.estaVacia() == false) {
            resultado = resultado + pilaOperadores.extraer() + " ";
        }

        return resultado;
    }

    public double evaluar(String postfija) {
        Pila pilaCalculo = new Pila();

        String formula = postfija + " ";

        for (int i = 0; i < formula.length(); i++) {
            String simbolo = formula.substring(i, i + 1);

            if (simbolo.equals(" ")) {
                continue;
            }

            switch (simbolo) {
                case "+":
                    double sumando2 = Double.parseDouble(pilaCalculo.extraer());
                    double sumando1 = Double.parseDouble(pilaCalculo.extraer());
                    pilaCalculo.ingresar(String.valueOf(sumando1 + sumando2));
                    break;

                case "-":
                    double sustraendo = Double.parseDouble(pilaCalculo.extraer());
                    double minuendo = Double.parseDouble(pilaCalculo.extraer());
                    pilaCalculo.ingresar(String.valueOf(minuendo - sustraendo));
                    break;

                case "*":
                    double multiplicador2 = Double.parseDouble(pilaCalculo.extraer());
                    double multiplicador1 = Double.parseDouble(pilaCalculo.extraer());
                    pilaCalculo.ingresar(String.valueOf(multiplicador1 * multiplicador2));
                    break;

                case "/":
                    double divisor = Double.parseDouble(pilaCalculo.extraer());
                    double dividendo = Double.parseDouble(pilaCalculo.extraer());
                    if (divisor == 0) {
                        throw new ArithmeticException("División entre cero.");
                    }
                    pilaCalculo.ingresar(String.valueOf(dividendo / divisor));
                    break;

                default:
                    String numeroCompleto = "";
                    while (i < formula.length() && !formula.substring(i, i + 1).equals(" ")) {
                        numeroCompleto = numeroCompleto + formula.substring(i, i + 1);
                        i++;
                    }
                    pilaCalculo.ingresar(numeroCompleto);
                    break;
            }
        }

        return Double.parseDouble(pilaCalculo.extraer());
    }
}
