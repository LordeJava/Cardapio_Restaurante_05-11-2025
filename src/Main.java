import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan1 = new Scanner(System.in);
        int escolha;

        System.out.println(
                " _________________________________\n" +
                        "|             Cardapio             |\n" +
                        "|__________________________________|\n" +
                        "| 1º Strogonoff de Frango Premium  |\n" +
                        "| 2º Macarronada Caseira Especial  |\n" +
                        "| 3º Arroz de Forno Completo       |\n" +
                        "| 4º Churrasco Misto da Casa       |\n" +
                        "| 5º Panqueca de Carne Tradicional |\n" +
                        "| 6º Frango Assado Inteiro         |\n" +
                        " __________________________________");
        System.out.print("Escolha um alimento: ");
        escolha = scan1.nextInt();
        scan1.nextLine(); // limpa buffer

        switch (escolha) {
            case 1:
                String alimento1 = "Strogonoff de Frango Premium";
                System.out.println("Deseja escolher uma Bebida?");
                String escolhaBebida = scan1.nextLine();

                switch (escolhaBebida) {
                    case "Sim":
                    case "sim":
                        System.out.println(
                                " __________________________________\n" +
                                        "|              Bebidas             |\n" +
                                        "|__________________________________|\n" +
                                        "| 1º Coca-Cola                     |\n" +
                                        "| 2º Fanta                         |\n" +
                                        "| 3º Guarana                       |\n" +
                                        "| 4º Pepsi                         |\n" +
                                        " __________________________________");
                        int escolhaFinal1 = scan1.nextInt();
                        switch (escolhaFinal1) {
                            case 1:
                                System.out.println("Você escolheu " + alimento1 + " e Coca-Cola para beber");
                                break;
                            case 2:
                                System.out.println("Você escolheu " + alimento1 + " e Fanta para beber");
                                break;
                            case 3:
                                System.out.println("Você escolheu " + alimento1 + " e Guarana para beber");
                                break;
                            case 4:
                                System.out.println("Você escolheu " + alimento1 + " e Pepsi para beber");
                                break;
                            default:
                                System.out.println("Escolha um número válido");
                                break;
                        }
                        break;
                    case "Não":
                    case "nao":
                    case "não":
                        System.out.println("Aproveite seu " + alimento1);
                        break;
                    default:
                        System.out.println("Escolha um valor válido");
                        break;
                }
                break;

            case 2:
                String alimento2 = "Macarronada Caseira Especial";
                System.out.println("Deseja escolher uma Bebida?");
                String escolhaBebida2 = scan1.nextLine();

                switch (escolhaBebida2) {
                    case "Sim":
                    case "sim":
                        System.out.println(
                                " __________________________________\n" +
                                        "|              Bebidas             |\n" +
                                        "|__________________________________|\n" +
                                        "| 1º Coca-Cola                     |\n" +
                                        "| 2º Fanta                         |\n" +
                                        "| 3º Guarana                       |\n" +
                                        "| 4º Pepsi                         |\n" +
                                        " __________________________________");
                        int escolhaFinal2 = scan1.nextInt();
                        switch (escolhaFinal2) {
                            case 1:
                                System.out.println("Você escolheu " + alimento2 + " e Coca-Cola para beber");
                                break;
                            case 2:
                                System.out.println("Você escolheu " + alimento2 + " e Fanta para beber");
                                break;
                            case 3:
                                System.out.println("Você escolheu " + alimento2 + " e Guarana para beber");
                                break;
                            case 4:
                                System.out.println("Você escolheu " + alimento2 + " e Pepsi para beber");
                                break;
                            default:
                                System.out.println("Escolha um número válido");
                                break;
                        }
                        break;
                    case "Não":
                    case "nao":
                    case "não":
                        System.out.println("Aproveite seu " + alimento2);
                        break;
                    default:
                        System.out.println("Escolha um valor válido");
                        break;
                }
                break;

            case 3:
                String alimento3 = "Arroz de Forno Completo";
                System.out.println("Deseja escolher uma Bebida?");
                String escolhaBebida3 = scan1.nextLine();

                switch (escolhaBebida3) {
                    case "Sim":
                    case "sim":
                        System.out.println(
                                " __________________________________\n" +
                                        "|              Bebidas             |\n" +
                                        "|__________________________________|\n" +
                                        "| 1º Coca-Cola                     |\n" +
                                        "| 2º Fanta                         |\n" +
                                        "| 3º Guarana                       |\n" +
                                        "| 4º Pepsi                         |\n" +
                                        " __________________________________");
                        int escolhaFinal3 = scan1.nextInt();
                        switch (escolhaFinal3) {
                            case 1:
                                System.out.println("Você escolheu " + alimento3 + " e Coca-Cola para beber");
                                break;
                            case 2:
                                System.out.println("Você escolheu " + alimento3 + " e Fanta para beber");
                                break;
                            case 3:
                                System.out.println("Você escolheu " + alimento3 + " e Guarana para beber");
                                break;
                            case 4:
                                System.out.println("Você escolheu " + alimento3 + " e Pepsi para beber");
                                break;
                            default:
                                System.out.println("Escolha um número válido");
                                break;
                        }
                        break;
                    case "Não":
                    case "nao":
                    case "não":
                        System.out.println("Aproveite seu " + alimento3);
                        break;
                    default:
                        System.out.println("Escolha um valor válido");
                        break;
                }
                break;

            case 4:
                String alimento4 = "Churrasco Misto da Casa";
                System.out.println("Deseja escolher uma Bebida?");
                String escolhaBebida4 = scan1.nextLine();

                switch (escolhaBebida4) {
                    case "Sim":
                    case "sim":
                        System.out.println(
                                " __________________________________\n" +
                                        "|              Bebidas             |\n" +
                                        "|__________________________________|\n" +
                                        "| 1º Coca-Cola                     |\n" +
                                        "| 2º Fanta                         |\n" +
                                        "| 3º Guarana                       |\n" +
                                        "| 4º Pepsi                         |\n" +
                                        " __________________________________");
                        int escolhaFinal4 = scan1.nextInt();
                        switch (escolhaFinal4) {
                            case 1:
                                System.out.println("Você escolheu " + alimento4 + " e Coca-Cola para beber");
                                break;
                            case 2:
                                System.out.println("Você escolheu " + alimento4 + " e Fanta para beber");
                                break;
                            case 3:
                                System.out.println("Você escolheu " + alimento4 + " e Guarana para beber");
                                break;
                            case 4:
                                System.out.println("Você escolheu " + alimento4 + " e Pepsi para beber");
                                break;
                            default:
                                System.out.println("Escolha um número válido");
                                break;
                        }
                        break;
                    case "Não":
                    case "nao":
                    case "não":
                        System.out.println("Aproveite seu " + alimento4);
                        break;
                    default:
                        System.out.println("Escolha um valor válido");
                        break;
                }
                break;

            case 5:
                String alimento5 = "Panqueca de Carne Tradicional";
                System.out.println("Deseja escolher uma Bebida?");
                String escolhaBebida5 = scan1.nextLine();

                switch (escolhaBebida5) {
                    case "Sim":
                    case "sim":
                        System.out.println(
                                " __________________________________\n" +
                                        "|              Bebidas             |\n" +
                                        "|__________________________________|\n" +
                                        "| 1º Coca-Cola                     |\n" +
                                        "| 2º Fanta                         |\n" +
                                        "| 3º Guarana                       |\n" +
                                        "| 4º Pepsi                         |\n" +
                                        " __________________________________");
                        int escolhaFinal5 = scan1.nextInt();
                        switch (escolhaFinal5) {
                            case 1:
                                System.out.println("Você escolheu " + alimento5 + " e Coca-Cola para beber");
                                break;
                            case 2:
                                System.out.println("Você escolheu " + alimento5 + " e Fanta para beber");
                                break;
                            case 3:
                                System.out.println("Você escolheu " + alimento5 + " e Guarana para beber");
                                break;
                            case 4:
                                System.out.println("Você escolheu " + alimento5 + " e Pepsi para beber");
                                break;
                            default:
                                System.out.println("Escolha um número válido");
                                break;
                        }
                        break;
                    case "Não":
                    case "nao":
                    case "não":
                        System.out.println("Aproveite seu " + alimento5);
                        break;
                    default:
                        System.out.println("Escolha um valor válido");
                        break;
                }
                break;

            case 6:
                String alimento6 = "Frango Assado Inteiro";
                System.out.println("Deseja escolher uma Bebida?");
                String escolhaBebida6 = scan1.nextLine();

                switch (escolhaBebida6) {
                    case "Sim":
                    case "sim":
                        System.out.println(
                                " __________________________________\n" +
                                        "|              Bebidas             |\n" +
                                        "|__________________________________|\n" +
                                        "| 1º Coca-Cola                     |\n" +
                                        "| 2º Fanta                         |\n" +
                                        "| 3º Guarana                       |\n" +
                                        "| 4º Pepsi                         |\n" +
                                        " __________________________________");
                        int escolhaFinal6 = scan1.nextInt();
                        switch (escolhaFinal6) {
                            case 1:
                                System.out.println("Você escolheu " + alimento6 + " e Coca-Cola para beber");
                                break;
                            case 2:
                                System.out.println("Você escolheu " + alimento6 + " e Fanta para beber");
                                break;
                            case 3:
                                System.out.println("Você escolheu " + alimento6 + " e Guarana para beber");
                                break;
                            case 4:
                                System.out.println("Você escolheu " + alimento6 + " e Pepsi para beber");
                                break;
                            default:
                                System.out.println("Escolha um número válido");
                                break;
                        }
                        break;
                    case "Não":
                    case "nao":
                    case "não":
                        System.out.println("Aproveite seu " + alimento6);
                        break;
                    default:
                        System.out.println("Escolha um valor válido");
                        break;
                }
                break;

            default:
                System.out.println("Escolha um número válido!");
                break;
        }

        scan1.close();
    }
}
