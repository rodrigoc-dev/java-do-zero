public class DivisaoCaixas {
    public static void main(String[] args){
        int caixasDeQueijo = 47;
        int vendedores = 5;
        int caixasPorVendedor = caixasDeQueijo / vendedores;
        int sobraCaixas = caixasDeQueijo % vendedores;
        char turno = 'M';

        System.out.println("No turno " + turno + " (manhã), há " + caixasDeQueijo + " caixas de queijo," + " e " + vendedores + " vendedores. Cada um leva " + caixasPorVendedor + " e sobram " + sobraCaixas + " no galpão.");
    }
}
