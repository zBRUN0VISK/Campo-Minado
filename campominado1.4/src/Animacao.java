public class Animacao {

    public static void animacao(int nivel) {
        System.out.println("\nCarregando tabuleiro...");

        String animal;
        int velocidade;

        switch (nivel) {
            case 1:
                animal = "🐇";
                velocidade = 80;
                break;

            case 2:
                animal = "🐕";
                velocidade = 120;
                break;

            case 3:
                animal = "🐢";
                velocidade = 180;
                break;

            default:
                animal = "🐾";
                velocidade = 80;
        }


        animacao(animal, velocidade);
    }

    public static void animacao(String animal, int velocidade) {
        System.out.print("\n");

        for (int i = 0; i <= 20; i++) {
            System.out.print("\r" + animal + " |");

            for (int j = 0; j < i; j++) System.out.print("█");
            for (int j = i; j < 20; j++) System.out.print("░");

            try { Thread.sleep(velocidade); } catch (Exception e) {}
        }

    }


}

