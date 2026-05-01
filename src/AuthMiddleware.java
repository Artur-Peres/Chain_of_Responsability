public class AuthMiddleware extends Middleware{
    @Override
    public boolean processar(Requisicao req) {
        if (req.getToken().trim().toLowerCase().equals("valido")){
            return proximo.processar(req);
        }
        System.out.println("AUTH: Token inválido → acesso negado");
        return false;
    }
}
