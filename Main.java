package OCP;


public class Main {
    public static void main(String[] args) {
        Folha f1 = new Folha();
        Pagamento c1 = new Contrato(2500.0f);
        Pagamento e1 = new Estagio(900.0f);
        Pagamento clt1 = new Clt(3600.45f);

        f1.add(c1);
        f1.add(e1);
        f1.add(clt1);

        System.out.println("Saldo atualizado da folha de pagamento: " + f1.calcular());

    }
}
