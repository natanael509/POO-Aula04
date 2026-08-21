package br.org.catolicasc.fabrica;

public class FabricaDeCarro {

    // Instância única estática privada
    private static FabricaDeCarro instancia;

    // Construtor privado impede chamadas 'new FabricaDeCarro()' externas
    private FabricaDeCarro() {}

    // Ponto de acesso global à instância
    public static FabricaDeCarro getInstancia() {
        if (instancia == null) {
            instancia = new FabricaDeCarro();
        }
        return instancia;
    }
}