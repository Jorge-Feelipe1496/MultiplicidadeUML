public class SmartPhone implements Celular, Navegador, Reprodutor {
    private String modelo;
    private String numero;
    private CaixaPostal caixaPostal;

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public CaixaPostal getCaixaPostal() {
        return caixaPostal;
    }

    public void setCaixaPostal(CaixaPostal caixaPostal) {
        this.caixaPostal = caixaPostal;
    }

    @Override
    public void ligar(String numero) {
        System.out.println("Ligando para " + numero);

    }

    @Override
    public void atender() {
        System.out.println("Atendendo chamada... ");

    }

    @Override
    public void enviarMensagem(String numero, String texto) {
        System.out.println("Enviando mensagem para " + numero + " Mensagem : " + texto );

    }

    @Override
    public void acessarCorreioVoz() {
        System.out.println("Acessando Correio de Voz ");

    }

    @Override
    public void exibirPagina(String url) {
        System.out.println("Exibindo Página " + url );

    }

    @Override
    public void novaAba() {
        System.out.println("Abrindo uma nova Aba ... ");

    }

    @Override
    public void atualizarPagina() {
        System.out.println("Atualizando a Página ... " );

    }

    @Override
    public void tocarMusica() {
        System.out.println("Tocando Música ... ");

    }

    @Override
    public void pausarMusica() {
        System.out.println("Pausando Música ... ");

    }

    @Override
    public void selecionarMusica(String nome) {
        System.out.println("Selecionando a Música " + nome );

    }




}
