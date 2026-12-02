package conexao;

import java.awt.Font;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class telaProdutos extends JFrame {
    // 1. Componentes da tela
     JLabel lblTitulo = new JLabel("Cadastro de Produtos — Empresa A");
    JLabel lblCodigo = new JLabel("Código:");
    JTextField txtCodigo = new JTextField();
    JLabel lblDescricao = new JLabel("Descrição:");
    JTextField txtDescricao = new JTextField();
    JLabel lblPreco = new JLabel("Preço (R$):");
    JTextField txtPreco = new JTextField();
    JLabel lblEstoque = new JLabel("Estoque:");
    JTextField txtEstoque = new JTextField();
    JButton btnSalvar = new JButton("Salvar");
    JButton btnAlterar = new JButton("Alterar");
    JButton btnExcluir = new JButton("Excluir");
    JButton btnLimpar = new JButton("Limpar");
    JButton btnBuscar = new JButton("Buscar");
    JButton btnEstoqueBaixo = new JButton("Estoque baixo");
    JButton btnListarTodos = new JButton("Listar todos");
    JButton btnValorEstoque = new JButton("Valor Total de Estoque");
    JLabel lblPesquisa = new JLabel("Pesquisar descrição:");
    JTextField txtPesquisa = new JTextField();
    JButton btnPesquisar = new JButton("Pesquisar");
    // A tabela: o modelo guarda os dados, o JTable mostra
    String[] colunas = {"ID", "Código", "Descrição", "Preço", "Estoque"};
    DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
        public boolean isCellEditable(int linha, int coluna) {
            return false; // a tabela é só para consulta
        }
    };
    JTable tabela = new JTable(modelo);
    JScrollPane rolagem = new JScrollPane(tabela);
    ProdutoDAO dao = new ProdutoDAO();
    int idSelecionado = 0; // 0 = nenhum produto selecionado
    // 2. Construtor: monta a tela
    public telaProdutos() {
        setTitle("Cadastro de Produtos");
        setSize(640, 530);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        // setBounds(x, y, largura, altura)
        lblTitulo.setBounds( 20, 15, 590, 25);
        lblCodigo.setBounds( 20, 55, 90, 25);
        txtCodigo.setBounds( 110, 55, 120, 25);
        lblDescricao.setBounds(250, 55, 80, 25);
        txtDescricao.setBounds(330, 55, 270, 25);
        lblPreco.setBounds( 20, 90, 90, 25);
        txtPreco.setBounds( 110, 90, 120, 25);
        lblEstoque.setBounds( 250, 90, 80, 25);
        txtEstoque.setBounds( 330, 90, 120, 25);
        btnSalvar.setBounds( 20, 130, 100, 30);
        btnAlterar.setBounds( 130, 130, 100, 30);
        btnExcluir.setBounds( 240, 130, 100, 30);
        btnLimpar.setBounds( 350, 130, 100, 30);
        btnBuscar.setBounds(460, 130, 100, 30);
        btnEstoqueBaixo.setBounds(20, 175, 150, 30);
        btnListarTodos.setBounds(180, 175, 150, 30);
        btnValorEstoque.setBounds(340, 175, 220, 30);
        lblPesquisa.setBounds(20, 220, 145, 25);
        txtPesquisa.setBounds(165, 220, 300, 25);
        btnPesquisar.setBounds(475, 220, 125, 25);
        rolagem.setBounds(20, 260, 580, 200);
        add(lblTitulo);
        add(lblCodigo);
        add(txtCodigo);
        add(lblDescricao);
        add(txtDescricao);
        add(lblPreco);
        add(txtPreco);
        add(lblEstoque);
        add(txtEstoque);
        add(btnSalvar);
        add(btnAlterar);
        add(btnExcluir);
        add(btnLimpar);
        add(btnBuscar);
        add(btnEstoqueBaixo);
        add(btnListarTodos);
        add(btnValorEstoque);
        add(lblPesquisa);
        add(txtPesquisa);
        add(btnPesquisar);
        add(rolagem);
        // largura de cada coluna da tabela
        tabela.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(80);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(270);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(80);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(70);
        // 3. Ações
        btnSalvar.addActionListener(e -> salvar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnLimpar.addActionListener(e -> limpar());
        btnBuscar.addActionListener(e -> buscar());
        btnEstoqueBaixo.addActionListener(e -> estoqueBaixo());
        btnListarTodos.addActionListener(e -> { txtPesquisa.setText(""); limpar(); carregarTabela(); });
        btnValorEstoque.addActionListener(e -> valorEstoque());
        btnPesquisar.addActionListener(e -> pesquisarDescricao());
        txtPesquisa.addActionListener(e -> { if (btnPesquisar.isEnabled()) pesquisarDescricao(); });
        tabela.getSelectionModel().addListSelectionListener(e -> selecionar());
    }
    // 4. Métodos das ações e da tabela
    private void salvar() {
        try {
            Produto p = lerCampos();
            dao.inserir(p);
            limpar();
            carregarTabela();
            JOptionPane.showMessageDialog(this, "Produto salvo com sucesso!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void alterar() {
        if (idSelecionado == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Produto p = lerCampos();
            p.setId(idSelecionado);
            dao.atualizar(p);
            limpar();
            carregarTabela();
            JOptionPane.showMessageDialog(this, "Produto alterado com sucesso!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
         } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluir() {
        if (idSelecionado == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmar = JOptionPane.showConfirmDialog(this,
                "Deseja excluir o produto selecionado?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (confirmar != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            dao.excluir(idSelecionado);
            limpar();
            carregarTabela();
            JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Produto lerCampos() {
        if (txtCodigo.getText().trim().isEmpty()
                || txtDescricao.getText().trim().isEmpty()
                || txtPreco.getText().trim().isEmpty()
                || txtEstoque.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }

        try {
            Produto p = new Produto();
            p.setCodigo(txtCodigo.getText().trim());
            p.setDescricao(txtDescricao.getText().trim());
            p.setPreco(Double.parseDouble(txtPreco.getText().trim().replace(',', '.')));
            p.setEstoque(Integer.parseInt(txtEstoque.getText().trim()));
            return p;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Preço e estoque devem conter valores numéricos válidos.");
        }
    }

    private void limpar() {
        txtCodigo.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
        tabela.clearSelection();
        idSelecionado = 0;
        txtCodigo.requestFocus();
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            return;
        }

        idSelecionado = Integer.parseInt(modelo.getValueAt(linha, 0).toString());
        txtCodigo.setText(modelo.getValueAt(linha, 1).toString());
        txtDescricao.setText(modelo.getValueAt(linha, 2).toString());
        txtPreco.setText(modelo.getValueAt(linha, 3).toString().replace('.', ','));
        txtEstoque.setText(modelo.getValueAt(linha, 4).toString());
    }

    private void carregarTabela() {
        modelo.setRowCount(0);
        try {
            List<Produto> produtos = dao.listar();
            for (Produto p : produtos) {
                modelo.addRow(new Object[]{
                    p.getId(), p.getCodigo(), p.getDescricao(),
                    p.getPreco(), p.getEstoque()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar produtos: " + ex.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Desafio 1: buscar por código
    private void buscar() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o código do produto.");
            return;
        }
        try {
            Produto p = BuscarProduto.buscarPorCodigo(codigo);
            limpar();
            if (p == null) {
                txtCodigo.setText(codigo);
                JOptionPane.showMessageDialog(this, "Produto não encontrado.");
                return;
            }
            idSelecionado = p.getId();
            txtCodigo.setText(p.getCodigo());
            txtDescricao.setText(p.getDescricao());
            txtPreco.setText(String.format(java.util.Locale.forLanguageTag("pt-BR"), "%.2f", p.getPreco()));
            txtEstoque.setText(String.valueOf(p.getEstoque()));
            JOptionPane.showMessageDialog(this, String.format(
                java.util.Locale.forLanguageTag("pt-BR"),
                "%s - %s | R$ %.2f | estoque %d",
                p.getCodigo(), p.getDescricao(), p.getPreco(), p.getEstoque()));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao buscar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Desafio 2: estoque abaixo do limite
    private void estoqueBaixo() {
        String entrada = JOptionPane.showInputDialog(this, "Informe o limite de estoque:");
        if (entrada == null) return;
        try {
            int limite = Integer.parseInt(entrada.trim());
            List<Produto> produtos = EstoqueBaixo.listarEstoqueBaixo(limite);
            limpar();
            modelo.setRowCount(0);
            for (Produto p : produtos) {
                modelo.addRow(new Object[]{p.getId(), p.getCodigo(), p.getDescricao(), p.getPreco(), p.getEstoque()});
            }
            if (produtos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum produto encontrado.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Informe um número inteiro válido.", "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao consultar estoque: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Desafio 3: valor total de todos os produtos
    private void valorEstoque() {
        try {
            java.math.BigDecimal total = ValorEstoque.valorTotalEstoque();
            String valor = java.text.NumberFormat.getCurrencyInstance(
                java.util.Locale.forLanguageTag("pt-BR")).format(total);
            JDialog janela = new JDialog(this, "Valor Total de Estoque", true);
            janela.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            janela.setResizable(false);

            JPanel painel = new JPanel(new java.awt.BorderLayout(0, 18));
            painel.setBorder(BorderFactory.createEmptyBorder(25, 35, 30, 35));

            JLabel titulo = new JLabel("Valor Total de Estoque", SwingConstants.CENTER);
            titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
            JLabel lblValor = new JLabel(valor, SwingConstants.CENTER);
            lblValor.setFont(new Font("SansSerif", Font.BOLD, 32));

            painel.add(titulo, java.awt.BorderLayout.NORTH);
            painel.add(lblValor, java.awt.BorderLayout.CENTER);
            janela.setContentPane(painel);
            janela.pack();
            janela.setLocationRelativeTo(this);
            janela.setVisible(true);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao calcular estoque: " + ex.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Desafio 4: filtrar a tabela pela descrição
    private void pesquisarDescricao() {
        try {
            String texto = txtPesquisa.getText().trim().toLowerCase(java.util.Locale.ROOT);
            List<Produto> produtos = dao.listar();
            List<Produto> encontrados = new java.util.ArrayList<>();
            for (Produto p : produtos) {
                if (p.getDescricao() != null
                        && p.getDescricao().toLowerCase(java.util.Locale.ROOT).contains(texto)) {
                    encontrados.add(p);
                }
            }
            limpar();
            modelo.setRowCount(0);
            for (Produto p : encontrados) {
                modelo.addRow(new Object[]{p.getId(), p.getCodigo(), p.getDescricao(),
                    p.getPreco(), p.getEstoque()});
            }
            if (encontrados.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum produto encontrado.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar: " + ex.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            telaProdutos tela = new telaProdutos();
            tela.btnSalvar.setEnabled(false);
            tela.btnAlterar.setEnabled(false);
            tela.btnExcluir.setEnabled(false);
            tela.btnBuscar.setEnabled(false);
            tela.btnEstoqueBaixo.setEnabled(false);
            tela.btnListarTodos.setEnabled(false);
            tela.btnValorEstoque.setEnabled(false);
            tela.btnPesquisar.setEnabled(false);
            tela.setVisible(true);
            new SwingWorker<List<Produto>, Void>() {
                @Override
                protected List<Produto> doInBackground() throws SQLException {
                    return tela.dao.listar();
                }
                @Override
                protected void done() {
                    try {
                        tela.modelo.setRowCount(0);
                        for (Produto p : get()) {
                            tela.modelo.addRow(new Object[]{p.getId(), p.getCodigo(), p.getDescricao(), p.getPreco(), p.getEstoque()});
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(tela, "Erro ao carregar produtos: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    } finally {
                        tela.btnSalvar.setEnabled(true);
                        tela.btnAlterar.setEnabled(true);
                        tela.btnExcluir.setEnabled(true);
                        tela.btnBuscar.setEnabled(true);
                        tela.btnEstoqueBaixo.setEnabled(true);
                        tela.btnListarTodos.setEnabled(true);
                        tela.btnValorEstoque.setEnabled(true);
                        tela.btnPesquisar.setEnabled(true);
                    }
                }
            }.execute();
        });
    }
}
