package Sistema.Produtos.Ex.Principal;
import javax.swing.JOptionPane;
import Sistema.Produtos.Ex.Produtos.Estoque;

import java.util.ArrayList;

public class Main {
    static ArrayList<Estoque> listaEstoque = new ArrayList<>();
    public static void main(String[] args) {
        String[] opcoes = {"Inserir", "Mostrar", "Sair" };

        while (true) {
            int lido =JOptionPane.showOptionDialog(
                    null,
                    "Escolha uma opcão",
                    "Menu",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            if (lido == 0){
                Inserir();
            }
            else if (lido == 1) {
                Mostrar();

            } else if (lido == 2) {
                System.exit(0);


            }

        }

    }
    public static void Inserir(){
        String[] tipos = {"Alimento", "Eletronico", "Roupa"};
        int tipo = JOptionPane.showOptionDialog(
                null,
                "Selecione o tipo",
                "Tipos",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                tipos,
                tipos[0]
        );

        String nome = JOptionPane.showInputDialog("Nome: ");
        String id = JOptionPane.showInputDialog("ID: ");
        Double preco = Double.parseDouble(JOptionPane.showInputDialog("preço: "));

        if(tipo == 0){
            Estoque.Alimentos Alimentoslista = new Estoque.Alimentos();
            Alimentoslista.setNome(nome);
            Alimentoslista.setId(id);
            Alimentoslista.setPreco(preco);
            Alimentoslista.setTipo("Alimento");

            String validade = JOptionPane.showInputDialog("Validade: ");
            String lote = JOptionPane.showInputDialog("Lote:");
            String conservacao = JOptionPane.showInputDialog("Conservação:");

            Alimentoslista.setDataValidade(validade);
            Alimentoslista.setLote(lote);
            Alimentoslista.setTipoConservacao(conservacao);

            listaEstoque.add(Alimentoslista);


        }
        else if (tipo == 1) {
            Estoque.Eletronicos Eletornicoslista = new Estoque.Eletronicos();
            Eletornicoslista.setNome(nome);
            Eletornicoslista.setId(id);
            Eletornicoslista.setPreco(preco);
            Eletornicoslista.setTipo("Eletronico");


            String marca = JOptionPane.showInputDialog("Marca:");
            Integer voltagem = Integer.parseInt(JOptionPane.showInputDialog("Voltagem:"));
            String garantia = JOptionPane.showInputDialog("Garantia:");

            Eletornicoslista.setMarca(marca);
            Eletornicoslista.setVoltagem(voltagem);
            Eletornicoslista.setGarantia(garantia);

            listaEstoque.add(Eletornicoslista);
        }
        else if (tipo == 2) {
            Estoque.Roupas Roupaslista = new Estoque.Roupas();
            Roupaslista.setNome(nome);
            Roupaslista.setId(id);
            Roupaslista.setPreco(preco);
            Roupaslista.setTipo("Roupa");

            String tamanho = JOptionPane.showInputDialog("Tamanho:");
            String cor = JOptionPane.showInputDialog("Cor:");
            String material = JOptionPane.showInputDialog("Material:");

            Roupaslista.setTamanho(tamanho);
            Roupaslista.setCor(cor);
            Roupaslista.setMaterial(material);

            listaEstoque.add(Roupaslista);


        }

    }

    public static void Mostrar(){
        if (listaEstoque.isEmpty()){
            JOptionPane.showMessageDialog(null,"Estoque vazio");
            return;
        }
        StringBuilder info = new StringBuilder();
        for (Estoque produtos: listaEstoque) {
            info.append(produtos.toString()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, info.toString());
    }
}

