
package main;

import model.DTO.BicicletaDTO;
import java.util.*;

// classe main/view ela interage com o usuario.
public class SistemaBikeMVC {

    public static void main(String[] args) {

        int opcao = -1;

        try (Scanner leitor = new Scanner(System.in, "UTF-8")) {

            BicicletaControle controller = new BicicletaControle();

            while (opcao != 0) {

                System.out.println("\n===== SISTEMA DE BIKE =====");
                System.out.println("1. Cadastrar Bike");
                System.out.println("2. Listar Bikes");
                System.out.println("3. Alterar Bike");
                System.out.println("4. Excluir Bike");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opcao: ");

                opcao = leitor.nextInt();
                leitor.nextLine();

                switch (opcao) {

                    case 1:
                        BicicletaDTO nova = new BicicletaDTO();

                        System.out.print("Marca: ");
                        nova.setMarca(leitor.nextLine());

                        System.out.print("Modelo: ");
                        nova.setModelo(leitor.nextLine());

                        System.out.print("Tipo: ");
                        nova.setTipo(leitor.nextLine());

                        System.out.print("Preco: ");
                        nova.setPreco(leitor.nextDouble());

                        controller.cadastrar(nova);
                        break;

                    case 2:
                        System.out.println("\n--- Lista de Bikes ---");
                        List<BicicletaDTO> lista = controller.listar();

                        for (BicicletaDTO b : lista) {
                            System.out.println("ID: " + b.getId()
                                    + " | Marca: " + b.getMarca()
                                    + " | Modelo: " + b.getModelo()
                                    + " | Tipo: " + b.getTipo()
                                    + " | Preco: " + b.getPreco());
                        }
                        break;

                    case 3:
                        BicicletaDTO editada = new BicicletaDTO();

                        System.out.print("ID da bike: ");
                        editada.setId(leitor.nextInt());
                        leitor.nextLine();

                        System.out.print("Nova Marca: ");
                        editada.setMarca(leitor.nextLine());

                        System.out.print("Novo Modelo: ");
                        editada.setModelo(leitor.nextLine());

                        System.out.print("Novo Tipo: ");
                        editada.setTipo(leitor.nextLine());

                        System.out.print("Novo Preco: ");
                        editada.setPreco(leitor.nextDouble());

                        controller.alterar(editada);
                        break;

                    case 4:
                        System.out.print("ID da bike para excluir: ");
                        int idExcluir = leitor.nextInt();
                        controller.excluir(idExcluir);
                        break;

                    case 0:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opcao invalida!");
                }
            }
        } 
    }
}