package cefetairbnb;

import principal_SophiaSilva.Cliente;
import principal_SophiaSilva.Hospedagem;
import principal_SophiaSilva.Imovel;

public class CefetAirbnb {
    
/*Você deverá construir um sistema simplificado para controlar as hospedagens realizadas pelos
prestadores de serviço de imóveis de aluguel para temporada – Cefet-airbnb.
Para isso, implemente as classes que julgar necessárias, considerando que você deverá incluir
os seguintes dados para teste da sua aplicação:
    • 2 imóveis;
    • 3 hospedagens para cada imóvel, de clientes diversos (pode ser 2 ou mais);
    • encerrar o faturamento para esses 2 imóveis, sabendo que o proprietário recebe apenas 70% do valor cobrado ao cliente;*/

    public static void main(String[] args) {
        // Há somente 2 imóveis para alugar.
        //Criar cada imóvel da classe imóvel que receberá o identificação, endereço e valor da diária
        //criando/instanciando os imóveis: 
        Imovel imovel1 = new Imovel(0000, "Rua Aurora Boreal", 500.0);
        Imovel imovel2 = new Imovel(6666, "Rua Arco-iris", 630.0);

        // 3 hospedagens para cada imóvel, de clientes diversos (pode ser 2 ou mais); O registro fica para quem fez a reserva
        // não pegarei o nome de todos que irão se hospedar e nem a quantidade
        //instanciando os clientes
        Cliente cliente1 = new Cliente("Caetano Veloso");
        Cliente cliente2 = new Cliente("Chico Cesar");
        Cliente cliente3 = new Cliente("Luiza Sonza");

        // Adicionando hospedagens aos imóveis: // 3 hospedagens para cada imóvel, ou 6 hospedagens no total
        // o array recebe o código do cliente, o nome do cliente e a quantidade de dias que eles ficarão hospedados
        imovel1.adicionarHospedagem(new Hospedagem(1, cliente1, 5));
        imovel1.adicionarHospedagem(new Hospedagem(2, cliente2, 3));
        imovel1.adicionarHospedagem(new Hospedagem(3, cliente2, 2));
        imovel2.adicionarHospedagem(new Hospedagem(4, cliente1, 7));
        imovel2.adicionarHospedagem(new Hospedagem(5, cliente2, 4));
        imovel2.adicionarHospedagem(new Hospedagem(6, cliente3, 2));

        

        //--------------------- CONTAS -----------------------------------
        // Calcular o faturamento para os imóveis
        // encerrar o faturamento para esses 2 imóveis, sabendo que o proprietário recebe apenas 70% do valor cobrado ao cliente;
        // logo, 30% do valor será da plataforma CefetAirbnb 
        //o faturamento será separado por imoveis. 
        
        //---------------------- IMOVEL 1 -----------------------
        double faturamentoImovel1 = 0;
        for (Hospedagem hospedagem : imovel1.getHospedagens()) {
            faturamentoImovel1 += hospedagem.calcularValorTotal(imovel1.getValorDiaria());
            }
        
        //----------------------  IMOVEL 2 --------------------
        double faturamentoImovel2 = 0;
        for (Hospedagem hospedagem : imovel2.getHospedagens()) {
            faturamentoImovel2 += hospedagem.calcularValorTotal(imovel2.getValorDiaria());
            }
        
        // --------- valor a pagar ao prestador (proprietário) -----------------
        //TVZ seria interessante ter criado um método para isso numa classe feita p/ o proprietário e que recebesse atributos como imovel e pagamento
        double pagamentoProprietarioImovel1 = 0.7 * faturamentoImovel1;
        double pagamentoProprietarioImovel2 = 0.7 * faturamentoImovel2;
        
        
        // ----------- valor a ser repassado para a administração (Cefet-airbnb) 
        double valorRepassadoCefet = faturamentoImovel1 - pagamentoProprietarioImovel1 + faturamentoImovel2 - pagamentoProprietarioImovel2;
        
               
        //Mensagens a serem exibidas para o proprietário dos imoveis a serem alugados
        System.out.println("Prezado Proprietário, seus imóveis foram alugados!! ");
        System.out.println(" ");
        System.out.println("Faturamento Imóvel 1: R$" + faturamentoImovel1+" .");
        System.out.println("Pagamento ao Proprietário Imóvel 1: R$" + pagamentoProprietarioImovel1+" .");
        System.out.println("***************************************************** ");
        System.out.println(" ");
        System.out.println("Faturamento Imóvel 2: R$" + faturamentoImovel2+" .");
        System.out.println("Pagamento ao Proprietário Imóvel 2: R$" + pagamentoProprietarioImovel2+" .");
        System.out.println("****************************************************** ");
        System.out.println(" ");
        System.out.println("Valor Repassado para a plataforma Cefet-airbnb: R$" + valorRepassadoCefet+" .");
        System.out.println("");
        System.out.println("****************************************************** ");
        System.out.println("Cefet-Airbnb, tornando incrível sua experiência!");
        System.out.println("");
    }
}