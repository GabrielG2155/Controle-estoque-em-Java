package Sistema.Produtos.Ex.Produtos;

public class Estoque {
    private String nome;
    private String id;
    private Double preco;
    private String tipo;
    private String dataValidade;

    public Estoque(String nome, String id, Double preco, String tipo, String dataValidade) {
        this.nome = nome;
        this.id = id;
        this.preco = preco;
        this.tipo = tipo;
        this.dataValidade = dataValidade;
    }

    public Estoque(){

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }

    @Override
    public String toString() {
        return
                "nome: " + nome +
                ", id: '" + id +
                ", preco: " + preco +
                ", tipo: " + tipo

                ;
    }

    public static class Alimentos extends Estoque{
        private String dataValidade;
        private String lote;
        private String tipoConservacao;

        public Alimentos(){

        }
        @Override
        public String getDataValidade() {
            return dataValidade;
        }

        @Override
        public void setDataValidade(String dataValidade) {
            this.dataValidade = dataValidade;
        }

        public String getLote() {
            return lote;
        }

        public void setLote(String lote) {
            this.lote = lote;
        }

        public String getTipoConservacao() {
            return tipoConservacao;
        }

        public void setTipoConservacao(String tipoConservacao) {
            this.tipoConservacao = tipoConservacao;
        }

        public Alimentos(String nome, String id, Double preco,
                         String tipo, String dataValidade,
                         String lote, String tipoConservacao) {

            super(nome, id, preco, tipo, dataValidade);

            this.dataValidade = dataValidade;
            this.lote = lote;
            this.tipoConservacao = tipoConservacao;
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", dataValidade: " + dataValidade +
                    ", lote: " + lote +
                    ", tipoConservacao: " + tipoConservacao
                    ;
        }
    }

    public static class Eletronicos extends Estoque{
        private String garantia;
        private String marca;
        private Integer voltagem;

        public Eletronicos(String nome, String id, Double preco, String tipo, String dataValidade, String marca, Integer voltagem, String garantia) {
            super( nome, id,  preco,  tipo,  dataValidade);
            this.marca = marca;
            this.voltagem = voltagem;
            this.garantia = garantia;
        }

        public Eletronicos(){

        }

        public String getGarantia() {
            return garantia;
        }

        public void setGarantia(String garantia) {
            this.garantia = garantia;
        }

        public String getMarca() {
            return marca;
        }

        public void setMarca(String marca) {
            this.marca = marca;
        }

        public Integer getVoltagem() {
            return voltagem;
        }

        public void setVoltagem(Integer voltagem) {
            this.voltagem = voltagem;
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", garantia: " + garantia +
                    ", marca=" + marca +
                    ", voltagem=" + voltagem;

        }
    }

    public static class Roupas extends Estoque{
        private String tamanho;
        private String cor;
        private String material;

        public Roupas(String nome, String id, Double preco, String tipo, String dataValidade, String tamanho, String cor, String material) {
            super( nome,  id,  preco,  tipo,  dataValidade);
            this.tamanho = tamanho;
            this.cor = cor;
            this.material = material;
        }

        public Roupas(){

        }

        public String getTamanho() {
            return tamanho;
        }

        public void setTamanho(String tamanho) {
            this.tamanho = tamanho;
        }

        public String getCor() {
            return cor;
        }

        public void setCor(String cor) {
            this.cor = cor;
        }

        public String getMaterial() {
            return material;
        }

        public void setMaterial(String material) {
            this.material = material;
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", tamanho: " + tamanho +
                    ", cor: " + cor +
                    ", material='" + material;
        }
    }

}
