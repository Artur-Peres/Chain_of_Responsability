public class Main {
    public static void main(String[] args) {
        Middleware auth = new AuthMiddleware();
        Middleware permissao = new PermissaoMiddleware();
        Middleware validacao = new ValidacaoMiddleware();
        Middleware log = new LogMiddleware();
        Middleware controller = new ControllerMiddleware();

        auth.setProximo(permissao);
        permissao.setProximo(validacao);
        validacao.setProximo(log);
        log.setProximo(controller);

        Requisicao requisicao = new Requisicao("admin","valido","ADMIN", false);
        auth.processar(requisicao);

        System.out.println();

        Requisicao requisicaoC2 = new Requisicao("admin","invalido","ADMIN", false);
        auth.processar(requisicaoC2);

        System.out.println();

        Requisicao requisicaoC3 = new Requisicao("admin","valido","sem", false);
        auth.processar(requisicaoC3);

        System.out.println();

        Requisicao requisicaoC4 = new Requisicao("admin","valido","ADMIN", true);
        auth.processar(requisicaoC4);
    }
}
