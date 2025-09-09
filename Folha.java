package OCP;

import java.util.ArrayList;
import java.util.List;

public class Folha {
    private float saldo;
    private List<Pagamento> listaFuncionarios;

    public Folha(){
        this.saldo = 0.0f;
        this.listaFuncionarios = new ArrayList<Pagamento>();

    }

    public void add (Pagamento pag){
        this.listaFuncionarios.add(pag);

    }

    public float getSaldo(){
        return this.saldo;
    }

    public float calcular() {

        for(Pagamento pag : listaFuncionarios) {
             this.saldo += pag.getSaldo();
         }

        return this.saldo;

    }
}
