
/* A empresa quer implantar um aplicativo de contabilidade em Java que realiza os cálculos de contas a pagar polimorficamente 
e que exiba uma relação dos valores totais a serem pagos aos empregados e contas, separadamente, e um resumo com o total de valores a serem pagos no mês.

valor total de custos por mês = gastos com funcionários + contas fixas 

Além de calcular os vencimentos que devem ser pagos a cada funcionário, a empresa deve calcular o valor a ser pago para cada uma de 
suas várias faturas (contas de mercadorias adquiridas, contas de luz, etc).

*/

package contabilidadefinal;

import ContabilidadeAtual.Assalariado;
import ContabilidadeAtual.AssalariadoComissionado;
import ContabilidadeAtual.Comissionado;
import ContabilidadeAtual.Concessionaria;
import ContabilidadeAtual.Terceirizado;
import ContabilidadeAtual.Titulo;


public class ContabilidadeFinal {
    
    public static void main(String[] args) {
        
     System.out.println("---------------------------------------------------------------------------");
        System.out.println("Bem vindos ao sistema de pagamentos mensais da empresa AuroraBoreal Ltda");
        System.out.println("------------------------------------------------------------------------");
                
        System.out.println("SALARIOS A PAGAR: ");
        
        // Assalariado(String nome, String sobrenome, int numIdentidade, double horasExtras)
        //1320
        Assalariado pessoa1 = new Assalariado("Marie", "Curie", 111111,0);
        double salarioAPagar = pessoa1.getValorAPagar(10, 10); 
        System.out.println("Funcionário Assalariado: Marie Curie, 111111, 0 horas extras, R$: "+salarioAPagar);
        
        //Terceirizado(String nome, String sobrenome, int numIdentidade, double horasExtras)
        // 10400.0 
        Terceirizado pessoa2 = new Terceirizado("Rosa", "Parks", 222222, 0);  
        double salarioAPagar2 = pessoa2.getValorAPagar(10, 10); 
        System.out.println("Funcionário Terceirizado: Rosa Parks, 222222, 0 horas extras, R$: "+salarioAPagar2*160);
        
        //Comissionado(String nome, String sobrenome, int numIdentidade, double horasExtras)
        //EXEMPLO: valor total da venda: 2050. Logo, o comissionado deve receber 6% desse valor que é = 123,00
        //
        Comissionado pessoa3 = new Comissionado ("Anne", "Frank", 333333,0);
        double salarioAPagar3 = pessoa3.getValorAPagar(10,10);
        System.out.println("Funcionario Comissionado: Anne Frank, 333333, 0 horas extras, R$: " + salarioAPagar3);
        
        //AssalariadoComissionado(double percentualBonus, String nome, String sobrenome, int numIdentidade, double horasExtras)
        AssalariadoComissionado pessoa4 = new AssalariadoComissionado(6, "Simone", "de Beauvoir", 444444, 0);
        double salarioAPagar4 = pessoa4.getValorAPagar(10,10);
        System.out.println("Funcionario A/C: Simone de Beauvoir, 444444, 0 horas extras, R$:" + (salarioAPagar4));
        
        double totalGastoComFuncionarios = salarioAPagar+(salarioAPagar2*160)+ salarioAPagar3 + salarioAPagar4;
        System.out.println("Total dos salários a pagar: R$" + totalGastoComFuncionarios);
        
        System.out.println("");
        System.out.println("CONTAS A PAGAR: ");
        
        //Titulo(int dia, int mes, double valor)
        //faturas Títulos – cujo valor será acrescido de 10% de multa quando pagas após o vencimento
        // Para contas atrasadas consideramos: o dia é maior que o dia de vencimento? o mês é maior que o mês de pagamento?
        //teste atraso: 332+10% = 365,2
        Titulo T = new Titulo(05,10,332.0);
        double tituloAPagar = T.getValorAPagar(8, 10);
        System.out.println("Título: R$ "+ tituloAPagar);
        
        //Concessionaria(int dia, int mes, double valor)
        Concessionaria Copasa = new Concessionaria(05,10,531.0) {};
        double aguaAPagar = Copasa.getValorAPagar(05, 10);
        System.out.println("Copasa: R$ "+ aguaAPagar);
        
        Concessionaria Cemig = new Concessionaria(05,10,835.0) {};
        double luzAPagar = Cemig.getValorAPagar(05, 10);
        System.out.println("Cemig: R$ "+ luzAPagar);
        
        Concessionaria SuperGasBrasil = new Concessionaria(05,10,200.0) {};
        double gasAPagar = SuperGasBrasil.getValorAPagar(05, 10);
        System.out.println("SuperGasBrasil: R$ "+ gasAPagar);
        
        double totalGastoComConcessionarias = tituloAPagar + aguaAPagar + luzAPagar + gasAPagar ;
        System.out.println("Total dos salários a pagar: R$" + totalGastoComConcessionarias);
        
        System.out.println("");
        System.out.println("----------- Gasto total do Mês -------------------");
        System.out.println("R$: "+(totalGastoComFuncionarios +totalGastoComConcessionarias) );
             
                
        
        
 
    }
    
}