

package ContabilidadeAtual;

import java.util.ArrayList;


public class ControlePagamento {

    // pagamentos: ArrayList<Passivo>
    // private ArrayList <String> respostaPadrao;
    // private ArrayList <String> respostaPadrao;
    private ArrayList <Passivo> payControl;
    
    public ArrayList<Passivo> getControlePagamento() {
        return payControl;
    }
    public void setControlePagamento(ArrayList<Passivo> payControl) {
        this.payControl = payControl;
    }

}
