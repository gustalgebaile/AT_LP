package Exe6;

import java.util.ArrayList;
import java.util.List;

public class MainDocumento {
    public static void main(String[] args) {
        List<Document> filaDeImpressao = new ArrayList<>();

        filaDeImpressao.add(new PdfDocument());
        filaDeImpressao.add(new HtmlDocument());
        filaDeImpressao.add(new WordDocument());

        System.out.println("--- Iniciando Fila de Impressão ---");
        for (Document doc : filaDeImpressao) {
            doc.print();
        }
    }
}
