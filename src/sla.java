import java.util.Scanner;

public class sla {
    public static void main(String[] args) {
        Scanner scan1 = new Scanner(System.in);
        int escolha;
        String escolhaBebida;

            System.out.println(
                    " _________________________________\n" +
                            "|             Cardapio             |\n" +
                            "|__________________________________|\n" +
                            "| 1º Strogonoff de Frango Premium  |\n" +
                            "| 2º Macarronada Caseira Especial  |\n" +
                            "| 3º Arroz de Forno Completo       |\n" +
                            "| 4º Churrasco Mis to da Casa      |\n" +
                            "| 5º Panqueca de Carne Tradicional |\n" +
                            "| 6º Frango Assado Inteiro         |\n" +
                            " __________________________________");
            System.out.print("Escolha um alimento: ");
            escolha = scan1.nextInt();
            scan1.nextLine();

            switch (escolha) {
                case 1:
                    String alimento1 = "Strogonoff de Frango Premium";
                    System.out.println("Deseja escolher uma Bebida?");
                    escolhaBebida = scan1.nextLine();
                    do {
                        switch (escolhaBebida) {
                            case "Sim":
                                System.out.println(
                                        " __________________________________\n" +
                                                "|              Bebidas             |\n" +
                                                "|__________________________________|\n" +
                                                "| 1º Coca-Cola                     |\n" +
                                                "| 2º Fanta                         |\n" +
                                                "| 3º Guarana                       |\n" +
                                                "| 4º Pepsi                         |\n" +
                                                " __________________________________");
                                int escolhaFinal = scan1.nextInt();
                                switch (escolhaFinal) {
                                    case 1:
                                        String Bebida = "Coca_Cola";
                                        System.out.println("Você escolheu " + alimento1 + " para comer e " + Bebida + " para beber");
                                        break;
                                    case 2:
                                        String Bebida2 = "Fanta";
                                        System.out.println("Você escolheu " + alimento1 + " para comer e " + Bebida2 + " para beber");
                                        break;
                                    case 3:
                                        String Bebida3 = "Guarana";
                                        System.out.println("Você escolheu " + alimento1 + " para comer e " + Bebida3 + " para beber");
                                        break;
                                    case 4:
                                        String Bebida4 = "Pepsi";
                                        System.out.println("Você escolheu " + alimento1 + " para comer e " + Bebida4 + " para beber");
                                        break;
                                    default:
                                        System.out.println("Escolha um numero valido");
                                        break;

                                }
                                break;
                            case "Não":
                                System.out.println("Aproveite seu " + alimento1);
                                break;
                            default:
                                System.out.println("Escolha um numero valido");
                                break;

                        }
                    } while (!escolhaBebida.equals("sim") && !escolhaBebida.equals("Sim") && !escolhaBebida.equals("Não") && !escolhaBebida.equals("não") && !escolhaBebida.equals("nao"));

            }
        }
    }