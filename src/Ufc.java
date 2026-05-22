import dominio.Lutadores;

public class Ufc {
    public static void main(String[] args) {
        Lutadores competidor00 = new Lutadores();
        Lutadores competidor01 = new Lutadores();
        boolean [] avaliacao = new boolean[2];

        competidor00.nome = "Higor";
        competidor00.idade = 25;
        competidor00.sexo = 'M';
        competidor00.esporte = true;
        competidor00.doenca = false;
        competidor00.vivo = true;

        competidor01.nome = "Robert";
        competidor01.idade = 23;
        competidor01.sexo = 'M';
        competidor01.esporte = true;
        competidor01.doenca = true;
        competidor01.vivo = true;

        avaliacao[0] = !competidor00.doenca && competidor00.esporte && competidor00.vivo;
        avaliacao[1] = !competidor01.doenca && competidor01.esporte && competidor01.vivo;

        System.out.println(avaliacao[0] && avaliacao[1]?"Luta marcada!":"Luta cancelada");
    }
}