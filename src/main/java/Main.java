public class Main {
    public static void main(String[] args) {
       Dueno[] duenos = new Dueno[500];
       Paciente[] pacientes = new Paciente[1000];

       //Arreglo de dueños
        for (int i = 0; i < 500; i++) {
            String telefono = "502-" + (i + 1);
            String nombre = "Dueño " + (i + 1);
            duenos[i] = new Dueno((long) (i + 1), nombre, telefono); // <--- Aquí la corrección.
        }

        //Arreglo de pacientes
        for (int i = 0; i < 1000; i++) {
            String especie = (i % 2 == 0) ? "perro" : "gato";
            String nombre = "Mascota " + (i + 1);
            pacientes[i] = new Paciente((long) (i + 1), nombre, especie);
            pacientes[i].setDueno(duenos[i / 2]);
        }

        // Imprimir los primeros 3 dueños
        System.out.println("---------- 👨🏻 Primeros 3 Dueños 👩🏻 ----------");
        for (int i = 0; i < 3; i++) {
            System.out.println(duenos[i].resumen());
        }

        // Imprimir las primeras 6 mascotas
        System.out.println("\n----------- 🐶 Primeras 6 Mascotas 🐱 ------------");
        for (int i = 0; i < 6; i++) {
            System.out.println(pacientes[i].resumen());
        }

        // Reporte 1: Conteo de cachorros
        int contadorCachorros = 0;
        for (int i = 0; i < pacientes.length; i++) {
            if (pacientes[i].esCachorro()) {
                contadorCachorros++;
            }
        }
        System.out.println("---------- Reporte: Conteo de Cachorros ----------");
        System.out.println("El número total de cachorros es: " + contadorCachorros + " 🥰");

        // Reporte 2: Distribución por especie
        int contadorPerros = 0;
        int contadorGatos = 0;
        for (int i = 0; i < pacientes.length; i++) {
            if (pacientes[i].getEspecie().equals("perro")) {
                contadorPerros++;
            } else {
                contadorGatos++;
            }
        }
        System.out.println("\n---------- Reporte: Distribución por Especie ------------");
        System.out.println("El número total de perros es: " + contadorPerros + " 🐶");
        System.out.println("El número total de gatos es: " + contadorGatos + " 🐱");

        // Reporte 3: Peso promedio por especie
        double sumaPesoPerros = 0.0;
        double sumaPesoGatos = 0.0;
        for (int i = 0; i < pacientes.length; i++) {
            if (pacientes[i].getEspecie().equals("perro")) {
                sumaPesoPerros += pacientes[i].getPesoKg();
            } else {
                sumaPesoGatos += pacientes[i].getPesoKg();
            }
        }
        System.out.println("\n---------- Reporte: Peso Promedio por Especie ----------");
        System.out.println("El peso promedio de los perros es: " + (sumaPesoPerros / contadorPerros) + " kg. 🐶");
        System.out.println("El peso promedio de los gatos es: " + (sumaPesoGatos / contadorGatos) + " kg. 🐱");

        // Reporte 4: Top 5 mascotas más longevas
        Paciente[] top5Longevas = new Paciente[5];
        int[] edadesTop5 = new int[5];

        for (int i = 0; i < pacientes.length; i++) {
            int edadActual = pacientes[i].getEdadMeses();
            for (int j = 0; j < 5; j++) {
                if (edadActual > edadesTop5[j]) {

                    for (int k = 4; k > j; k--) {
                        top5Longevas[k] = top5Longevas[k - 1];
                        edadesTop5[k] = edadesTop5[k - 1];
                    }
                    top5Longevas[j] = pacientes[i];
                    edadesTop5[j] = edadActual;
                    break;
                }
            }
        }

        System.out.println("\n---------- 🐶⌛ Reporte: Top 5 Mascotas más Longevas ⌛🐱 ----------");
        for (int i = 0; i < 5; i++) {
            if (top5Longevas[i] != null) {
                System.out.println("Posición " + (i + 1) + ": " + top5Longevas[i].resumen());
            }
        }

        // Arreglo de citas
        Cita[] citas = new Cita[40];
        java.time.LocalDateTime fechaBase = java.time.LocalDateTime.now().plusDays(1);

        for (int i = 0; i < 40; i++) {
            long id = i + 1;
            java.time.LocalDateTime fechaCita = fechaBase.plusHours(i);

            Dueno duenoAsignado = duenos[i / 2];
            Paciente pacienteAsignado = pacientes[i];
            citas[i] = new Cita(id, pacienteAsignado, duenoAsignado, fechaCita );
        }

        // Acciones en las citas (Parte D)
        for (int i = 0; i < citas.length; i++) {
            if (citas[i].getId() % 2 == 0) { // Si el ID es par
                citas[i].reagendar(citas[i].getFechaHora().plusDays(1));
            } else if (citas[i].getId() % 3 == 0) { // Si el ID es múltiplo de 3
                citas[i].cancelar("No puede asistir 😭");
            } else { // Las restantes
                citas[i].marcarAtendida();
            }
        }

        // Resumen final de las citas (Parte D)
        System.out.println("\n----------- 🐶📅 Resumen Final de Citas 🐱📅 -----------");
        for (int i = 0; i < citas.length; i++) {
            System.out.println(citas[i].resumen());
        }
    }

}
