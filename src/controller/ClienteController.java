package controller;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.time.LocalDate;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import dao.ClienteDAO;
import model.Cliente;
import view.TelaCliente;

public class ClienteController {

    private TelaCliente tela;
    private ClienteDAO clienteDAO;
    private DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ClienteController(TelaCliente tela) {
        this.tela = tela;
        this.clienteDAO = new ClienteDAO();
    }

    public void salvar() {

        String nome = tela.getTxtNome().getText().trim();
        String sobrenome = tela.getTxtSobrenome().getText().trim();
        String nomeMae = tela.getTxtNomeMae().getText().trim();
        String cpf = tela.getTxtCpf().getText().trim();
        String dataNascimento = tela.getTxtDataNascimento().getText().trim();
        String endereco = tela.getTxtEndereco().getText().trim();
        String cep = tela.getTxtCep().getText().trim();

        if (nome.isEmpty() || sobrenome.isEmpty() || nomeMae.isEmpty() || cpf.isEmpty() || dataNascimento.isEmpty() || endereco.isEmpty() || cep.isEmpty()) {

            JOptionPane.showMessageDialog(
                tela,
                "Preencha todos os campos, exceto nome do pai caso necessário.",
                "Atenção",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            String idTexto = tela.getTxtId().getText().trim();

            Cliente cliente = new Cliente();

            cliente.setNome(tela.getTxtNome().getText());
            cliente.setSobrenome(tela.getTxtSobrenome().getText());
            cliente.setNomeMae(tela.getTxtNomeMae().getText());
            cliente.setNomePai(tela.getTxtNomePai().getText());
            cliente.setCpf(tela.getTxtCpf().getText());
            String data = tela.getTxtDataNascimento().getText().trim();
            if (!data.isEmpty() && !data.equals("__/__/____") && !data.contains("_")) {
            	cliente.setDataNascimento(LocalDate.parse(data, formatador));}
            cliente.setEndereco(tela.getTxtEndereco().getText());
            cliente.setCep(tela.getTxtCep().getText());
  

            if (idTexto.isEmpty()) {
                clienteDAO.salvar(cliente);

                JOptionPane.showMessageDialog(
                    tela,
                    "Cliente salvo com sucesso."
                );

            } else {

                cliente.setId(Integer.parseInt(idTexto));

                clienteDAO.atualizar(cliente);

                JOptionPane.showMessageDialog(
                    tela,
                    "Cliente atualizado com sucesso."
                );
            }

            limpar();
            carregarTabela();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                tela,
                "Erro ao salvar: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void excluir() {

        int linha = tela.getTabelaClientes().getSelectedRow();

        if (linha == -1) {

            JOptionPane.showMessageDialog(
                tela,
                "Selecione um cliente na tabela para excluir.",
                "Atenção",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
            tela,
            "Deseja realmente excluir o cliente selecionado?",
            "Confirmação",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int id = Integer.parseInt(
                tela.getTxtId().getText()
            );

            clienteDAO.excluir(id);

            JOptionPane.showMessageDialog(
                tela,
                "Cliente excluído com sucesso."
            );

            limpar();

            carregarTabela();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                tela,
                "Erro ao excluir: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void limpar() {

        tela.getTxtId().setText("");
        tela.getTxtNome().setText("");
        tela.getTxtSobrenome().setText("");
        tela.getTxtNomeMae().setText("");
        tela.getTxtNomePai().setText("");
        tela.getTxtCpf().setText("");
        tela.getTxtDataNascimento().setText("");
        tela.getTxtEndereco().setText("");
        tela.getTxtCep().setText("");

        tela.getTxtNome().requestFocus();

        tela.getTabelaClientes().clearSelection();
    }

    public void carregarTabela() {

        DefaultTableModel modelo = (DefaultTableModel) tela.getTabelaClientes().getModel();

        modelo.setRowCount(0);

        try {

            List<Cliente> clientes = clienteDAO.listar();

            int i;

            for (i = 0; i < clientes.size(); i++) {

                Cliente c = clientes.get(i);

                modelo.addRow(
                    new Object[] {
                        c.getId(),
                        c.getNome(),
                        c.getSobrenome(),
                        c.getNomeMae(),
                        c.getNomePai(),
                        c.getCpf(),
                        c.getDataNascimento(),
                        c.getEndereco(),
                        c.getCep()
                    }
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                tela,
                "Erro ao carregar tabela: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void preencherFormulario() {

        int linha = tela.getTabelaClientes().getSelectedRow();

        if (linha != -1) {

            tela.getTxtId().setText(tela.getTabelaClientes().getValueAt(linha, 0).toString());
            tela.getTxtNome().setText(tela.getTabelaClientes().getValueAt(linha, 1).toString());
            tela.getTxtSobrenome().setText(tela.getTabelaClientes().getValueAt(linha, 2).toString());
            tela.getTxtNomeMae().setText(tela.getTabelaClientes().getValueAt(linha, 3).toString());
            tela.getTxtNomePai().setText(tela.getTabelaClientes().getValueAt(linha, 4).toString());
            tela.getTxtCpf().setText(tela.getTabelaClientes().getValueAt(linha, 5).toString());
            tela.getTxtDataNascimento().setText(tela.getTabelaClientes().getValueAt(linha, 6).toString());
            tela.getTxtEndereco().setText(tela.getTabelaClientes().getValueAt(linha, 7).toString());
            tela.getTxtCep().setText(tela.getTabelaClientes().getValueAt(linha, 8).toString());
        }
    }
}