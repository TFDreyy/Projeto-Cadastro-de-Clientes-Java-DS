package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import controller.ClienteController;

public class TelaCliente extends JFrame {

    private static final long serialVersionUID = 1L;

    private JLabel lblId;
    private JLabel lblNome;
    private JLabel lblSobrenome;
    private JLabel lblNomeMae;
    private JLabel lblNomePai;
    private JLabel lblCpf;
    private JLabel lblDataNascimento;
    private JLabel lblEndereco;
    private JLabel lblCep;
    

    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtSobrenome;
    private JTextField txtNomeMae;
    private JTextField txtNomePai;
    private JTextField txtCpf;
    private JTextField txtDataNascimento;
    private JTextField txtEndereco;
    private JTextField txtCep;



    private JButton btnNovo;
    private JButton btnSalvar;
    private JButton btnExcluir;
    private JButton btnLimpar;

    private JTable tabelaClientes;
    private DefaultTableModel modeloTabela;

    private ClienteController controller;

    public TelaCliente() {

        setTitle("Cadastro");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        criarComponentes();

        controller = new ClienteController(this);

        configurarEventos();

        controller.carregarTabela();
    }

    private void criarComponentes() {

        JPanel painelFormulario = new JPanel(new GridLayout(0, 2, 10, 10));

        painelFormulario.setBorder(
            BorderFactory.createTitledBorder("Dados do Cliente")
        );

        lblId = new JLabel("ID:");
        txtId = new JTextField();
        txtId.setEditable(false);
        lblNome = new JLabel("Nome:");
        txtNome = new JTextField();
        lblSobrenome = new JLabel("Sobrenome:");
        txtSobrenome = new JTextField();
        lblNomeMae = new JLabel("Nome da mãe:");
        txtNomeMae = new JTextField();
        lblNomePai = new JLabel("Nome do pai:");
        txtNomePai = new JTextField();
        lblCpf = new JLabel("CPF:");
        txtCpf = new JTextField();
        lblDataNascimento = new JLabel("Data Nascimento:");
        txtDataNascimento = new JTextField();
        lblEndereco = new JLabel("Endereço:");
        txtEndereco = new JTextField();
        lblCep = new JLabel("CEP:");
        txtCep = new JTextField();


        painelFormulario.add(lblId);
        painelFormulario.add(txtId);
        painelFormulario.add(lblNome);
        painelFormulario.add(txtNome);
        painelFormulario.add(lblSobrenome);
        painelFormulario.add(txtSobrenome);
        painelFormulario.add(lblNomeMae);
        painelFormulario.add(txtNomeMae);
        painelFormulario.add(lblNomePai);
        painelFormulario.add(txtNomePai);
        painelFormulario.add(lblCpf);
        painelFormulario.add(txtCpf);
        painelFormulario.add(lblDataNascimento);
        painelFormulario.add(txtDataNascimento);
        painelFormulario.add(lblEndereco);
        painelFormulario.add(txtEndereco);
        painelFormulario.add(lblCep);
        painelFormulario.add(txtCep);


        JScrollPane scrollFormulario = new JScrollPane(painelFormulario);

        JPanel painelTopo = new JPanel(new BorderLayout());

        painelTopo.add(
            scrollFormulario,
            BorderLayout.CENTER
        );

        painelTopo.setPreferredSize(
            new Dimension(1000, 350)
        );

        add(painelTopo, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(
            new Object[] { "ID", "Nome", "Sobrenome", "Nome da Mãe", "Nome do Pai", "CPF", "Data de Nascimento", "Endereço", "CEP" }, 0
        ) {

            private static final long serialVersionUID = 1L;

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaClientes = new JTable(modeloTabela);

        JScrollPane scrollPane = new JScrollPane(tabelaClientes);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Lista")
        );

        add(scrollPane, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        btnNovo = new JButton("Novo");
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);

        add(painelBotoes, BorderLayout.SOUTH);
    }

    private void configurarEventos() {

        btnNovo.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.limpar();
            }
        });

        btnSalvar.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.salvar();
            }
        });

        btnExcluir.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.excluir();
            }
        });

        btnLimpar.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.limpar();
            }
        });

        tabelaClientes.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                controller.preencherFormulario();
            }
        });
    }

    public JTextField getTxtId() {
        return txtId;
    }

    public JTextField getTxtNome() {
        return txtNome;
    }

    public JTextField getTxtSobrenome() {
        return txtSobrenome;
    }
    
    public JTextField getTxtNomeMae() {
        return txtNomeMae;
    }
    
    public JTextField getTxtNomePai() {
        return txtNomePai;
    }


    public JTextField getTxtCpf() {
        return txtCpf;
    }

    public JTextField getTxtDataNascimento() {
        return txtDataNascimento;
    }

    public JTextField getTxtEndereco() {
        return txtEndereco;
    }

   

    public JTextField getTxtCep() {
        return txtCep;
    }

    public JTable getTabelaClientes() {
        return tabelaClientes;
    }
}
