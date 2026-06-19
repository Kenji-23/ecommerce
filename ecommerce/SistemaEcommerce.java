import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SistemaEcommerce {
    private static Scanner entrada = new Scanner(System.in);
    private static Carrinho carrinho = new Carrinho();

    public static void iniciar() {
        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarProduto();
                    break;
                case 2:
                    listarProdutos();
                    break;
                case 3:
                    alterarProduto();
                    break;
                case 4:
                    excluirProduto();
                    break;
                case 5:
                    cadastrarUsuario();
                    break;
                case 6:
                    listarUsuarios();
                    break;
                case 7:
                    alterarUsuario();
                    break;
                case 8:
                    excluirUsuario();
                    break;
                case 9:
                    adicionarAoCarrinho();
                    break;
                case 10:
                    removerDoCarrinho();
                    break;
                case 11:
                    carrinho.listarItens();
                    break;
                case 12:
                    finalizarCompra();
                    break;
                case 13:
                    relatorioVendas();
                    relatorioProdutosMaisVendidos();
                    relatorioUsuariosMaisAtivos();
                    break;
                case 0:
                    System.out.println("Programa terminado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }

            System.out.println();
        } while (opcao != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n*_*_* SISTEMA DE COMERCIO ELETRONICO *_*_*\n");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Alterar produto");
        System.out.println("4 - Excluir produto");
        System.out.println("5 - Cadastrar usuario");
        System.out.println("6 - Listar usuarios");
        System.out.println("7 - Alterar usuario");
        System.out.println("8 - Excluir usuario");
        System.out.println("9 - Adicionar produto ao carrinho");
        System.out.println("10 - Remover produto do carrinho");
        System.out.println("11 - Ver carrinho");
        System.out.println("12 - Finalizar compra");
        System.out.println("13 - Relatorios");
        System.out.println("0 - Sair");
    }

    private static void cadastrarProduto() {
        try {
            String nome = lerTexto("Nome: ");
            String descricao = lerTexto("Descricao: ");
            double preco = lerDouble("Preco: ");
            String categoria = lerTexto("Categoria: ");
            int estoque = lerInteiro("Estoque: ");

            Connection conexao = Conexao.conectar();
            String sql = "INSERT INTO produtos (nome, descricao, preco, categoria, estoque) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setString(1, nome);
            comando.setString(2, descricao);
            comando.setDouble(3, preco);
            comando.setString(4, categoria);
            comando.setInt(5, estoque);
            comando.executeUpdate();

            comando.close();
            conexao.close();
            System.out.println("Produto cadastrado com sucesso.");
        } catch (Exception erro) {
            System.out.println("Erro ao cadastrar produto: " + erro.getMessage());
        }
    }

    private static void listarProdutos() {
        try {
            Connection conexao = Conexao.conectar();
            Statement comando = conexao.createStatement();
            ResultSet resultado = comando.executeQuery("SELECT * FROM produtos ORDER BY id");

            System.out.println("--- Produtos ---");
            while (resultado.next()) {
                Produto produto = criarProduto(resultado);
                System.out.println(produto);
            }

            resultado.close();
            comando.close();
            conexao.close();
        } catch (Exception erro) {
            System.out.println("Erro ao listar produtos: " + erro.getMessage());
        }
    }

    private static void alterarProduto() {
        try {
            listarProdutos();
            int id = lerInteiro("ID do produto para alterar: ");
            String nome = lerTexto("Novo nome: ");
            String descricao = lerTexto("Nova descricao: ");
            double preco = lerDouble("Novo preco: ");
            String categoria = lerTexto("Nova categoria: ");
            int estoque = lerInteiro("Novo estoque: ");

            Connection conexao = Conexao.conectar();
            String sql = "UPDATE produtos SET nome=?, descricao=?, preco=?, categoria=?, estoque=? WHERE id=?";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setString(1, nome);
            comando.setString(2, descricao);
            comando.setDouble(3, preco);
            comando.setString(4, categoria);
            comando.setInt(5, estoque);
            comando.setInt(6, id);
            comando.executeUpdate();

            comando.close();
            conexao.close();
            System.out.println("Produto alterado com sucesso.");
        } catch (Exception erro) {
            System.out.println("Erro ao alterar produto: " + erro.getMessage());
        }
    }

    private static void excluirProduto() {
        try {
            listarProdutos();
            int id = lerInteiro("ID do produto para excluir: ");

            Connection conexao = Conexao.conectar();
            PreparedStatement comando = conexao.prepareStatement("DELETE FROM produtos WHERE id=?");
            comando.setInt(1, id);
            comando.executeUpdate();

            comando.close();
            conexao.close();
            System.out.println("Produto excluido com sucesso.");
        } catch (Exception erro) {
            System.out.println("Erro ao excluir produto: " + erro.getMessage());
        }
    }

    private static void cadastrarUsuario() {
        try {
            String nome = lerTexto("Nome: ");
            String email = lerTexto("E-mail: ");
            String senha = lerTexto("Senha: ");
            String endereco = lerTexto("Endereco: ");
            String telefone = lerTexto("Telefone: ");

            Connection conexao = Conexao.conectar();
            String sql = "INSERT INTO usuarios (nome, email, senha, endereco, telefone) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setString(1, nome);
            comando.setString(2, email);
            comando.setString(3, senha);
            comando.setString(4, endereco);
            comando.setString(5, telefone);
            comando.executeUpdate();

            comando.close();
            conexao.close();
            System.out.println("Usuario cadastrado com sucesso.");
        } catch (Exception erro) {
            System.out.println("Erro ao cadastrar usuario: " + erro.getMessage());
        }
    }

    private static void listarUsuarios() {
        try {
            Connection conexao = Conexao.conectar();
            Statement comando = conexao.createStatement();
            ResultSet resultado = comando.executeQuery("SELECT * FROM usuarios ORDER BY id");

            System.out.println("--- Usuarios ---");
            while (resultado.next()) {
                Usuario usuario = criarUsuario(resultado);
                System.out.println(usuario);
            }

            resultado.close();
            comando.close();
            conexao.close();
        } catch (Exception erro) {
            System.out.println("Erro ao listar usuarios: " + erro.getMessage());
        }
    }

    private static void alterarUsuario() {
        try {
            listarUsuarios();
            int id = lerInteiro("ID do usuario para alterar: ");
            String nome = lerTexto("Novo nome: ");
            String email = lerTexto("Novo e-mail: ");
            String senha = lerTexto("Nova senha: ");
            String endereco = lerTexto("Novo endereco: ");
            String telefone = lerTexto("Novo telefone: ");

            Connection conexao = Conexao.conectar();
            String sql = "UPDATE usuarios SET nome=?, email=?, senha=?, endereco=?, telefone=? WHERE id=?";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setString(1, nome);
            comando.setString(2, email);
            comando.setString(3, senha);
            comando.setString(4, endereco);
            comando.setString(5, telefone);
            comando.setInt(6, id);
            comando.executeUpdate();

            comando.close();
            conexao.close();
            System.out.println("Usuario alterado com sucesso.");
        } catch (Exception erro) {
            System.out.println("Erro ao alterar usuario: " + erro.getMessage());
        }
    }

    private static void excluirUsuario() {
        try {
            listarUsuarios();
            int id = lerInteiro("ID do usuario para excluir: ");

            Connection conexao = Conexao.conectar();
            PreparedStatement comando = conexao.prepareStatement("DELETE FROM usuarios WHERE id=?");
            comando.setInt(1, id);
            comando.executeUpdate();

            comando.close();
            conexao.close();
            System.out.println("Usuario excluido com sucesso.");
        } catch (Exception erro) {
            System.out.println("Erro ao excluir usuario: " + erro.getMessage());
        }
    }

    private static void adicionarAoCarrinho() {
        listarProdutos();
        int id = lerInteiro("ID do produto: ");
        Produto produto = procurarProduto(id);

        if (produto == null) {
            System.out.println("Produto nao encontrado.");
            return;
        }

        int quantidade = lerInteiro("Quantidade: ");
        carrinho.adicionarProduto(produto, quantidade);
    }

    private static void removerDoCarrinho() {
        carrinho.listarItens();
        int id = lerInteiro("ID do produto para remover: ");
        carrinho.removerProduto(id);
    }

    private static void finalizarCompra() {
        try {
            if (carrinho.estaVazio()) {
                System.out.println("Carrinho vazio.");
                return;
            }

            listarUsuarios();
            int idUsuario = lerInteiro("ID do usuario comprador: ");
            Usuario usuario = procurarUsuario(idUsuario);

            if (usuario == null) {
                System.out.println("Usuario nao encontrado.");
                return;
            }

            Connection conexao = Conexao.conectar();
            conexao.setAutoCommit(false);

            String data = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String sqlPedido = "INSERT INTO pedidos (usuario_id, total, data_compra, status) VALUES (?, ?, ?, ?)";
            PreparedStatement comandoPedido = conexao.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS);
            comandoPedido.setInt(1, usuario.getId());
            comandoPedido.setDouble(2, carrinho.calcularTotal());
            comandoPedido.setString(3, data);
            comandoPedido.setString(4, "Pendente");
            comandoPedido.executeUpdate();

            ResultSet chave = comandoPedido.getGeneratedKeys();
            chave.next();
            int idPedido = chave.getInt(1);

            for (ItemCarrinho item : carrinho.getItens()) {
                Produto produto = item.getProduto();

                String sqlItem = "INSERT INTO itens_pedido (pedido_id, produto_id, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";
                PreparedStatement comandoItem = conexao.prepareStatement(sqlItem);
                comandoItem.setInt(1, idPedido);
                comandoItem.setInt(2, produto.getId());
                comandoItem.setInt(3, item.getQuantidade());
                comandoItem.setDouble(4, produto.getPreco());
                comandoItem.executeUpdate();
                comandoItem.close();

                String sqlEstoque = "UPDATE produtos SET estoque = estoque - ? WHERE id = ?";
                PreparedStatement comandoEstoque = conexao.prepareStatement(sqlEstoque);
                comandoEstoque.setInt(1, item.getQuantidade());
                comandoEstoque.setInt(2, produto.getId());
                comandoEstoque.executeUpdate();
                comandoEstoque.close();
            }

            conexao.commit();
            chave.close();
            comandoPedido.close();
            conexao.close();

            carrinho.limpar();
            System.out.println("Compra finalizada com sucesso. Pedido numero: " + idPedido);
        } catch (Exception erro) {
            System.out.println("Erro ao finalizar compra: " + erro.getMessage());
        }
    }

    private static void relatorioVendas() {
        try {
            Connection conexao = Conexao.conectar();
            String sql = "SELECT p.id, u.nome, p.total, p.data_compra, p.status FROM pedidos p INNER JOIN usuarios u ON p.usuario_id = u.id";
            Statement comando = conexao.createStatement();
            ResultSet resultado = comando.executeQuery(sql);

            System.out.println("--- Relatorio de Vendas ---");
            while (resultado.next()) {
                System.out.println("Pedido: " + resultado.getInt("id")
                        + " | Usuario: " + resultado.getString("nome")
                        + " | Total: " + resultado.getDouble("total")
                        + " CVE | Data: " + resultado.getString("data_compra")
                        + " | Status: " + resultado.getString("status"));
            }

            resultado.close();
            comando.close();
            conexao.close();
        } catch (Exception erro) {
            System.out.println("Erro no relatorio de vendas: " + erro.getMessage());
        }
    }

    private static void relatorioProdutosMaisVendidos() {
        try {
            Connection conexao = Conexao.conectar();
            String sql = "SELECT pr.nome, SUM(i.quantidade) AS total_vendido "
                    + "FROM itens_pedido i INNER JOIN produtos pr ON i.produto_id = pr.id "
                    + "GROUP BY pr.nome ORDER BY total_vendido DESC";
            Statement comando = conexao.createStatement();
            ResultSet resultado = comando.executeQuery(sql);

            System.out.println("--- Produtos Mais Vendidos ---");
            while (resultado.next()) {
                System.out.println(resultado.getString("nome")
                        + " | Quantidade vendida: " + resultado.getInt("total_vendido"));
            }

            resultado.close();
            comando.close();
            conexao.close();
        } catch (Exception erro) {
            System.out.println("Erro no relatorio de produtos: " + erro.getMessage());
        }
    }

    private static void relatorioUsuariosMaisAtivos() {
        try {
            Connection conexao = Conexao.conectar();
            String sql = "SELECT u.nome, COUNT(p.id) AS total_pedidos "
                    + "FROM usuarios u LEFT JOIN pedidos p ON u.id = p.usuario_id "
                    + "GROUP BY u.nome ORDER BY total_pedidos DESC";
            Statement comando = conexao.createStatement();
            ResultSet resultado = comando.executeQuery(sql);

            System.out.println("--- Usuarios Mais Ativos ---");
            while (resultado.next()) {
                System.out.println(resultado.getString("nome")
                        + " | Pedidos: " + resultado.getInt("total_pedidos"));
            }

            resultado.close();
            comando.close();
            conexao.close();
        } catch (Exception erro) {
            System.out.println("Erro no relatorio de usuarios: " + erro.getMessage());
        }
    }

    private static Produto procurarProduto(int id) {
        try {
            Connection conexao = Conexao.conectar();
            PreparedStatement comando = conexao.prepareStatement("SELECT * FROM produtos WHERE id=?");
            comando.setInt(1, id);
            ResultSet resultado = comando.executeQuery();

            Produto produto = null;
            if (resultado.next()) {
                produto = criarProduto(resultado);
            }

            resultado.close();
            comando.close();
            conexao.close();
            return produto;
        } catch (Exception erro) {
            System.out.println("Erro ao procurar produto: " + erro.getMessage());
            return null;
        }
    }

    private static Usuario procurarUsuario(int id) {
        try {
            Connection conexao = Conexao.conectar();
            PreparedStatement comando = conexao.prepareStatement("SELECT * FROM usuarios WHERE id=?");
            comando.setInt(1, id);
            ResultSet resultado = comando.executeQuery();

            Usuario usuario = null;
            if (resultado.next()) {
                usuario = criarUsuario(resultado);
            }

            resultado.close();
            comando.close();
            conexao.close();
            return usuario;
        } catch (Exception erro) {
            System.out.println("Erro ao procurar usuario: " + erro.getMessage());
            return null;
        }
    }

    private static Produto criarProduto(ResultSet resultado) throws Exception {
        return new Produto(
                resultado.getInt("id"),
                resultado.getString("nome"),
                resultado.getString("descricao"),
                resultado.getDouble("preco"),
                resultado.getString("categoria"),
                resultado.getInt("estoque")
        );
    }

    private static Usuario criarUsuario(ResultSet resultado) throws Exception {
        return new Usuario(
                resultado.getInt("id"),
                resultado.getString("nome"),
                resultado.getString("email"),
                resultado.getString("senha"),
                resultado.getString("endereco"),
                resultado.getString("telefone")
        );
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(entrada.nextLine());
            } catch (Exception erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(entrada.nextLine());
            } catch (Exception erro) {
                System.out.println("Digite um numero valido.");
            }
        }
    }
}
