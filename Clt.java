package OCP;

public class Clt implements Pagamento{

    private float salario;

    public Clt (float sal){
        this.salario = sal;

    }

    public float getSaldo(){
        return this.salario;
    }
}
