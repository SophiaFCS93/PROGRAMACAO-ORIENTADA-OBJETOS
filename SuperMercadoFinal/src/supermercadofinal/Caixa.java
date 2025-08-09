

package supermercadofinal;

//importando os pacotes necessários no decorrer do desenvolvimento do codigo
import java.util.Scanner;
import principal_supernosso.Estoque;
import principal_supernosso.ItemDeProduto;
import principal_supernosso.Produto;
import principal_supernosso.Venda;

public class Caixa {

    public static void main(String[] args) {
                
        //---------------------------- SETUP----------------------------------
        
        Produto p1 = new Produto (11111, "Detergente ABC", 1.00); 
        Produto p2 = new Produto (22222, "Sabão em pó", 6.50); 
        Produto p3 = new Produto (33333, "Shampoo Beleza Fácil", 12.00); 
        Produto p4 = new Produto (44444,"Creme dental Colgate", 3.50); 
        Produto p5 = new Produto (55555, "Sabonete Nivea", 1.80); 
        Produto p6 = new Produto (66666, "Biscoito Maizena", 2.00);         
        Produto p7 = new Produto (77777, "Leite desnatado Parmalat", 3.00); 
        
        
        ItemDeProduto i1 = new ItemDeProduto (05, 0, p1);
        ItemDeProduto i2 = new ItemDeProduto (05, 0, p2);
        ItemDeProduto i3 = new ItemDeProduto (05, 0, p3);
        ItemDeProduto i4 = new ItemDeProduto (05, 0, p4);
        ItemDeProduto i5 = new ItemDeProduto (05, 0, p5);
        ItemDeProduto i6 = new ItemDeProduto (05, 0, p6);
        ItemDeProduto i7 = new ItemDeProduto (05, 0, p7);
        
        Estoque estoque = new Estoque();
        estoque.adicionaItemDeProduto(i1);
        estoque.adicionaItemDeProduto(i2);
        estoque.adicionaItemDeProduto(i3);
        estoque.adicionaItemDeProduto(i4);
        estoque.adicionaItemDeProduto(i5);
        estoque.adicionaItemDeProduto(i6);
        estoque.adicionaItemDeProduto(i7); 
        
        //-----------------  MENU----------------------------------
        System.out.println("Bem-vindo ao supernosso!");
        System.out.println("");
        System.out.println("******PRODUTOS******");
        System.out.println("CODIGO  - DESCRIÇÃO  -  VALOR");
        System.out.println(p1.getCodigo()+ " - "+ p1.getDescricao()+ " - " +p1.getPrecoUnitario());
        System.out.println(p2.getCodigo()+ " - "+ p2.getDescricao()+ " - " +p2.getPrecoUnitario());
        System.out.println(p3.getCodigo()+ " - "+ p3.getDescricao()+ " - " +p3.getPrecoUnitario());
        System.out.println(p4.getCodigo()+ " - "+ p4.getDescricao()+ " - " +p4.getPrecoUnitario());
        System.out.println(p5.getCodigo()+ " - "+ p5.getDescricao()+ " - " +p5.getPrecoUnitario());
        System.out.println(p6.getCodigo()+ " - "+ p6.getDescricao()+ " - " +p6.getPrecoUnitario());
        System.out.println(p7.getCodigo()+ " - "+ p7.getDescricao()+ " - " +p7.getPrecoUnitario());
        System.out.println("");
        System.out.println("0 para sair");
        
        //SOLICITA E VERIFICA SE O CODIGO EXISTE
        int cod_desejado=1; // pois zero finaliza a compra e soma o valor a ser pago
        Venda venda = new Venda ();//objeto da classe venda
        
        while (cod_desejado!=0){ //enquanto o codifo inserido for diferente de zeo, perg o codigo do preoduto e a quantidade
            System.out.println("Digite o código do produto: ");
            Scanner scannerTeclado = new Scanner(System.in);
            cod_desejado = scannerTeclado.nextInt();
            
            if (cod_desejado==0){//quando o codigo desejado for zero, para de perg o codigo e a quantidade
            break; 
            }

           while (estoque.buscaProdutoPorCodigo(cod_desejado) ==false){
                System.out.println("Digite um código válido:");
                cod_desejado = scannerTeclado.nextInt();
           }       
            System.out.println("Digite a quantidade desejada: "); // SE O CODIGO EXISTIR, PERGUNTA A QUANTIDADE DESEJADA
            int qntd_desejada = scannerTeclado.nextInt(); 

            //VERIFICA SE A QUANTIDADE EXISTE
            while (estoque.buscaProdutoPorQuantidade(qntd_desejada, cod_desejado) ==false){
                System.out.println("Digite uma quantidade válida:");
                qntd_desejada = scannerTeclado.nextInt();
           }  
        
        //inserir o produto e a quantidade em um objeto da classe Venda.
         venda.adicionaProdutosVendidos(estoque.buscarProdutoDoEstoque(cod_desejado), qntd_desejada);        
       }
        
        //--------------------------CONTAS -----------------------------
        //CALCULO DO VALOR TOTAL
        double valorTotal = venda.somaProduto();
        System.out.println("Valor total da compra: " + valorTotal);
        
        
        
        
        
    }
    
}
