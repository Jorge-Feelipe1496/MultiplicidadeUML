public class Main {
    public static void main(String[] args) {
        SmartPhone meuPhone = new SmartPhone();

        meuPhone.ligar("73988688918");
        meuPhone.atender();
        meuPhone.enviarMensagem("73988688918","Eae Como vai");
        meuPhone.acessarCorreioVoz();

        meuPhone.atualizarPagina();
        meuPhone.exibirPagina("www.dio.me.en");
        meuPhone.novaAba();

        meuPhone.selecionarMusica("da sua escolha");
        meuPhone.pausarMusica();
        meuPhone.tocarMusica();



    }
}
