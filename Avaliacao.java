void main() {

    // Total Defeitos: TD
    // Total Lotes: TL
    // Peças defeituosas: PD

    int TD = 0;
    int TL = 0;

    while (true) {

        int PD = Integer.parseInt(
            IO.readln("Escreva a quantidade de peças defeituosas: ")
        );

        if (PD < 0) {

            if (TL == 0) {

                IO.println("Nenhum lote foi analisado.");

            } else {

                break;
            }

        } else {

            TD += PD;
            TL++;
        }
    }

    if (TL > 0) {

        double mediaDefeitos =
            (double) TD / TL;

        IO.println("Total de defeitos: " + TD);
        IO.println("Lotes analisados: " + TL);
        IO.println("Média de defeitos: " + mediaDefeitos);

        if (mediaDefeitos <= 2) {

            IO.println("Máquina Regulada (Excelente)");

        } else if (mediaDefeitos > 2 &&
                   mediaDefeitos <= 5) {

            IO.println("Alerta: Necessita de Manutenção Preventiva");

        } else {

            IO.println("Paragem Crítica: Máquina Danificada");
        }
    }
}