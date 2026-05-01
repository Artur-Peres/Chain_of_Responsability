public class PermissaoMiddleware extends Middleware{
    @Override
    public boolean processar(Requisicao req) {
        if (req.getPermissao().trim().toUpperCase().equals("ADMIN")){
            return proximo.processar(req);
        }
        System.out.println("PERMISSÃO: Acesso negado");
        return false;
    }
}
