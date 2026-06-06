import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

public class TelaSistema extends JFrame {

    ArrayList<Colaborador> funcionarios = new ArrayList<>();

    CardLayout cardLayout = new CardLayout();
    JPanel telas = new JPanel(cardLayout);

    DefaultTableModel modeloTabela;
    JTable tabela;

    Color fundo = new Color(190, 190, 190);
    Color azulClaro = new Color(200, 219, 248);
    Color azulCard = new Color(157, 196, 228);
    Color azulBotao = new Color(39, 132, 239);

    public TelaSistema() {
        setTitle("Sistema Folha de Pagamento");
        setSize(1000, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        criarMenu();
        criarCadastroPadrao();
        criarCadastroComissionado();
        criarCadastroProducao();
        criarFolha();

        add(telas);
        setVisible(true);
    }

    private JLabel titulo(String texto) {
        JLabel label = new JLabel(texto, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 34));
        label.setForeground(new Color(50, 50, 50));
        return label;
    }

    private JButton botao(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(azulBotao);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        return btn;
    }

    private JTextField campo() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Arial", Font.PLAIN, 16));
        txt.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return txt;
    }

    private JLabel label(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Arial", Font.BOLD, 16));
        return lbl;
    }

    private JPanel painelBase() {
        JPanel painel = new JPanel();
        painel.setBackground(fundo);
        painel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        return painel;
    }

    private void criarMenu() {
        JPanel menu = painelBase();
        menu.setLayout(new BorderLayout(0, 30));

        JLabel titulo = titulo("Sistema Folha de Pagamento");
        menu.add(titulo, BorderLayout.NORTH);

        JPanel cards = new JPanel();
        cards.setBackground(fundo);
        cards.setLayout(new GridLayout(4, 1, 0, 18));

        adicionarCard(cards, "1 - Cadastrar Funcionário Padrão", "padrao");
        adicionarCard(cards, "2 - Cadastrar Funcionário Comissionado", "comissionado");
        adicionarCard(cards, "3 - Cadastrar Funcionário Produção", "producao");

        JPanel cardFolha = criarCard("4 - Gerar Folha de Pagamento");
        JButton btnFolha = botao("");
        btnFolha.addActionListener(e -> {
            atualizarTabela();
            cardLayout.show(telas, "folha");
        });
        cardFolha.add(btnFolha, BorderLayout.EAST);
        cards.add(cardFolha);

        menu.add(cards, BorderLayout.CENTER);
        telas.add(menu, "menu");
    }

    private void adicionarCard(JPanel cards, String texto, String destino) {
        JPanel card = criarCard(texto);
        JButton btn = botao("");
        btn.addActionListener(e -> cardLayout.show(telas, destino));
        card.add(btn, BorderLayout.EAST);
        cards.add(card);
    }

    private JPanel criarCard(String texto) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(azulCard);
        card.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Arial", Font.BOLD, 26));

        card.add(lbl, BorderLayout.WEST);
        return card;
    }

    private void criarCadastroPadrao() {
        JPanel base = painelBase();
        base.setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(7, 1, 10, 10));
        form.setBackground(azulClaro);
        form.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JTextField registro = campo();
        JTextField nome = campo();

        JButton salvar = botao("Salvar");
        JButton voltar = botao("Voltar");

        form.add(titulo("Cadastro Funcionário Padrão"));
        form.add(label("Número de Registro"));
        form.add(registro);
        form.add(label("Nome Completo"));
        form.add(nome);

        JPanel botoes = new JPanel();
        botoes.setBackground(azulClaro);
        botoes.add(salvar);
        botoes.add(voltar);
        form.add(botoes);

        salvar.addActionListener(e -> {
            if (registro.getText().isEmpty() || nome.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
                return;
            }

            funcionarios.add(new Colaborador(
                    registro.getText(),
                    nome.getText(),
                    "Padrão",
                    2000
            ));

            registro.setText("");
            nome.setText("");

            JOptionPane.showMessageDialog(null, "Funcionário cadastrado!");
        });

        voltar.addActionListener(e -> cardLayout.show(telas, "menu"));

        base.add(form, BorderLayout.CENTER);
        telas.add(base, "padrao");
    }

    private void criarCadastroComissionado() {
        JPanel base = painelBase();
        base.setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(11, 1, 8, 8));
        form.setBackground(azulClaro);
        form.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JTextField registro = campo();
        JTextField nome = campo();
        JTextField vendas = campo();
        JTextField percentual = campo();

        JButton salvar = botao("Salvar");
        JButton voltar = botao("Voltar");

        form.add(titulo("Cadastro Funcionário Comissionado"));
        form.add(label("Número de Registro"));
        form.add(registro);
        form.add(label("Nome Completo"));
        form.add(nome);
        form.add(label("Valor de Vendas"));
        form.add(vendas);
        form.add(label("Percentual Comissão"));
        form.add(percentual);

        JPanel botoes = new JPanel();
        botoes.setBackground(azulClaro);
        botoes.add(salvar);
        botoes.add(voltar);
        form.add(botoes);

        salvar.addActionListener(e -> {
            try {
                double valorVendas = Double.parseDouble(vendas.getText());
                double valorPercentual = Double.parseDouble(percentual.getText());

                if (valorVendas < 0 || valorPercentual < 0) {
                    JOptionPane.showMessageDialog(null, "Não use números negativos!");
                    return;
                }

                double comissao = (valorVendas * valorPercentual) / 100;
                double salario = 2000 + comissao;

                funcionarios.add(new Colaborador(
                        registro.getText(),
                        nome.getText(),
                        "Comissionado",
                        salario
                ));

                registro.setText("");
                nome.setText("");
                vendas.setText("");
                percentual.setText("");

                JOptionPane.showMessageDialog(null, "Funcionário cadastrado!");

            } catch (Exception erro) {
                JOptionPane.showMessageDialog(null, "Digite valores válidos!");
            }
        });

        voltar.addActionListener(e -> cardLayout.show(telas, "menu"));

        base.add(form, BorderLayout.CENTER);
        telas.add(base, "comissionado");
    }

    private void criarCadastroProducao() {
        JPanel base = painelBase();
        base.setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(11, 1, 8, 8));
        form.setBackground(azulClaro);
        form.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JTextField registro = campo();
        JTextField nome = campo();
        JTextField valorPeca = campo();
        JTextField quantidade = campo();

        JButton salvar = botao("Salvar");
        JButton voltar = botao("Voltar");

        form.add(titulo("Cadastro Funcionário Produção"));
        form.add(label("Número de Registro"));
        form.add(registro);
        form.add(label("Nome Completo"));
        form.add(nome);
        form.add(label("Valor por Peça"));
        form.add(valorPeca);
        form.add(label("Quantidade Produzida"));
        form.add(quantidade);

        JPanel botoes = new JPanel();
        botoes.setBackground(azulClaro);
        botoes.add(salvar);
        botoes.add(voltar);
        form.add(botoes);

        salvar.addActionListener(e -> {
            try {
                double peca = Double.parseDouble(valorPeca.getText());
                double qtd = Double.parseDouble(quantidade.getText());

                if (peca < 0 || qtd < 0) {
                    JOptionPane.showMessageDialog(null, "Não use números negativos!");
                    return;
                }

                double bonus = peca * qtd;
                double salario = 2000 + bonus;

                funcionarios.add(new Colaborador(
                        registro.getText(),
                        nome.getText(),
                        "Produção",
                        salario
                ));

                registro.setText("");
                nome.setText("");
                valorPeca.setText("");
                quantidade.setText("");

                JOptionPane.showMessageDialog(null, "Funcionário cadastrado!");

            } catch (Exception erro) {
                JOptionPane.showMessageDialog(null, "Digite valores válidos!");
            }
        });

        voltar.addActionListener(e -> cardLayout.show(telas, "menu"));

        base.add(form, BorderLayout.CENTER);
        telas.add(base, "producao");
    }

    private void criarFolha() {
        JPanel base = painelBase();
        base.setLayout(new BorderLayout(0, 20));

        JLabel titulo = titulo("Folha de Pagamento");
        base.add(titulo, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel();
        modeloTabela.addColumn("Registro");
        modeloTabela.addColumn("Nome");
        modeloTabela.addColumn("Tipo");
        modeloTabela.addColumn("Salário");

        tabela = new JTable(modeloTabela);
        tabela.setFont(new Font("Arial", Font.PLAIN, 15));
        tabela.setRowHeight(32);

        JTableHeader header = tabela.getTableHeader();
        header.setBackground(azulBotao);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 16));

        JScrollPane scroll = new JScrollPane(tabela);

        JButton excluir = botao("🗑️ Excluir");
        JButton voltar = botao("Voltar");

        JPanel botoes = new JPanel();
        botoes.setBackground(fundo);
        botoes.add(excluir);
        botoes.add(voltar);

        excluir.addActionListener(e -> {
            int linha = tabela.getSelectedRow();

            if (linha >= 0) {
                funcionarios.remove(linha);
                atualizarTabela();
            } else {
                JOptionPane.showMessageDialog(null, "Selecione um funcionário!");
            }
        });

        voltar.addActionListener(e -> cardLayout.show(telas, "menu"));

        base.add(scroll, BorderLayout.CENTER);
        base.add(botoes, BorderLayout.SOUTH);

        telas.add(base, "folha");
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);

        for (Colaborador f : funcionarios) {
            modeloTabela.addRow(new Object[]{
                    f.getRegistro(),
                    f.getNome(),
                    f.getTipo(),
                    "R$ " + String.format("%.2f", f.getSalario())
            });
        }
    }
}