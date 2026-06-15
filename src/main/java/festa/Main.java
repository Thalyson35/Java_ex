package festa;

public class Main {

    public static void main(String[] args) {

        FestaAniversario festa = new FestaAniversario();

        festa.setTema("Super-Heróis");
        festa.setAniversariante("João");
        festa.setQuantidadeConvidados(50);
        festa.setLocal("Salão de Festas Alegria");
        festa.setCusto(3500.00);

        System.out.println("Tema: " + festa.getTema());
        System.out.println("Aniversariante: " + festa.getAniversariante());
        System.out.println("Quantidade de convidados: " + festa.getQuantidadeConvidados());
        System.out.println("Local: " + festa.getLocal());
        System.out.println("Custo da festa: R$ " + festa.getCusto());
    }
}