import java.util.*;

class Candidato {
    private String nome;
    private int numero;
    private int votos;

    public Candidato(String nome, int numero) {
        this.nome = nome;
        this.numero = numero;
        this.votos = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNumero() {
        return numero;
    }

    public int getVotos() {
        return votos;
    }

    public void adicionarVoto() {
        votos++;
    }
}

public class VotacaoSindico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Candidato> candidatos = new ArrayList<>();

        System.out.println("=== Cadastro de Candidatos a Síndico ===");
        System.out.print("Quantos candidatos deseja cadastrar? ");
        int qtdCandidatos = sc.nextInt();
        sc.nextLine(); // consumir quebra de linha

        for (int i = 0; i < qtdCandidatos; i++) {
            System.out.print("Nome do candidato " + (i+1) + ": ");
            String nome = sc.nextLine();
            System.out.print("Número do candidato " + (i+1) + ": ");
            int numero = sc.nextInt();
            sc.nextLine();
            candidatos.add(new Candidato(nome, numero));
        }

        System.out.println("\n=== Votação ===");
        System.out.print("Quantos eleitores participarão da votação? ");
        int qtdEleitores = sc.nextInt();

        for (int i = 0; i < qtdEleitores; i++) {
            System.out.println("\nEleitor " + (i+1) + ", escolha seu candidato:");
            for (Candidato c : candidatos) {
                System.out.println("[" + c.getNumero() + "] " + c.getNome());
            }
            int voto;
            while (true) {
                System.out.print("Digite o número do candidato: ");
                voto = sc.nextInt();
                Optional<Candidato> escolhido = candidatos.stream()
                        .filter(c -> c.getNumero() == voto)
                        .findFirst();

                if (escolhido.isPresent()) {
                    escolhido.get().adicionarVoto();
                    break;
                } else {
                    System.out.println("Número inválido. Tente novamente.");
                }
            }
        }

        System.out.println("\n=== Resultado da Votação ===");
        int totalVotos = candidatos.stream().mapToInt(Candidato::getVotos).sum();

        candidatos.sort((c1, c2) -> Integer.compare(c2.getVotos(), c1.getVotos()));

        for (Candidato c : candidatos) {
            double percentual = (totalVotos > 0) ? (c.getVotos() * 100.0 / totalVotos) : 0;
            System.out.printf("%s (Nº %d) - %d votos (%.2f%%)%n",
                    c.getNome(), c.getNumero(), c.getVotos(), percentual);
        }

        if (!candidatos.isEmpty()) {
            Candidato vencedor = candidatos.get(0);
            double percentual = (totalVotos > 0) ? (vencedor.getVotos() * 100.0 / totalVotos) : 0;
            System.out.printf("\nVencedor: %s (Nº %d) com %.2f%% dos votos!\n",
                    vencedor.getNome(), vencedor.getNumero(), percentual);
        }

        sc.close();
    }
}
