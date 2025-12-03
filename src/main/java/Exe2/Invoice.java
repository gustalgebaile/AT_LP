package Exe2;

public class Invoice {
    public String clientName;
    public String clientEmail;
    public double amount;
    public int typeCode;

    public void process() {
        // Conversão do número mágico para um Objeto de Valor (Enum)
        TipoNota tipoNota = TipoNota.fromCodigo(this.typeCode);

        // Lógica de impressão simplificada (sem ifs repetidos)
        System.out.println("Processando nota do tipo: " + tipoNota.getDescricao());

        System.out.println("--- NOTA FISCAL ---");
        System.out.println("Cliente: " + clientName);
        System.out.println("Valor: R$ " + amount);
        // Reutilização da lógica centralizada no Enum
        System.out.println("Tipo: " + tipoNota.getDescricao());
        System.out.println("---------------------");

        // Construção da nota usando a mesma fonte
        String corpoNota = "--- NOTA FISCAL ---\n" +
                "Cliente: " + clientName + "\n" +
                "Valor: R$ " + amount + "\n" +
                "Tipo: " + tipoNota.getDescricao() + "\n" +
                "---------------------";

        enviarPorEmail(clientEmail, corpoNota);
    }

    private void enviarPorEmail(String email, String conteudo) {
        if (email == null || !email.contains("@")) {
            System.out.println("Email inválido. Falha no envio.");
            return;
        }
        System.out.println("Enviando email para: " + email);
        System.out.println("Conteúdo:\n" + conteudo);
    }
}
