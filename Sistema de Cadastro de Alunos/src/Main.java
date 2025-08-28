import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {
    private JTextField nomeField, idadeField, matriculaField, buscaField;
    private JButton cadastrarButton, excluirButton, buscarButton;
    private JTable tabela;
    private DefaultTableModel modelo;

    public Main() {
        setTitle("Sistema de Cadastro de Alunos");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel superior - Cadastro
        JPanel painelCadastro = new JPanel(new GridLayout(2, 4, 5, 5));
        painelCadastro.add(new JLabel("Nome:"));
        nomeField = new JTextField();
        painelCadastro.add(nomeField);

        painelCadastro.add(new JLabel("Idade:"));
        idadeField = new JTextField();
        painelCadastro.add(idadeField);

        painelCadastro.add(new JLabel("Matrícula:"));
        matriculaField = new JTextField();
        painelCadastro.add(matriculaField);

        cadastrarButton = new JButton("Cadastrar");
        painelCadastro.add(cadastrarButton);

        // Modelo e tabela
        modelo = new DefaultTableModel(new String[]{"Nome", "Idade", "Matrícula"}, 0);
        tabela = new JTable(modelo);
        JScrollPane scrollPane = new JScrollPane(tabela);

        // Painel inferior - Busca e exclusão
        JPanel painelBusca = new JPanel();
        buscaField = new JTextField(15);
        buscarButton = new JButton("Buscar");
        excluirButton = new JButton("Excluir");
        painelBusca.add(new JLabel("Buscar (Nome/Matrícula):"));
        painelBusca.add(buscaField);
        painelBusca.add(buscarButton);
        painelBusca.add(excluirButton);

        // Adicionar ao frame
        add(painelCadastro, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(painelBusca, BorderLayout.SOUTH);

        // Ações
        cadastrarButton.addActionListener(e -> {
            String nome = nomeField.getText().trim();
            String idade = idadeField.getText().trim();
            String matricula = matriculaField.getText().trim();

            if (!nome.isEmpty() && !idade.isEmpty() && !matricula.isEmpty()) {
                modelo.addRow(new Object[]{nome, idade, matricula});
                nomeField.setText("");
                idadeField.setText("");
                matriculaField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            }
        });

        excluirButton.addActionListener(e -> {
            int selectedRow = tabela.getSelectedRow();
            if (selectedRow != -1) {
                modelo.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um aluno para excluir!");
            }
        });

        buscarButton.addActionListener(e -> {
            String busca = buscaField.getText().trim().toLowerCase();
            if (busca.isEmpty()) return;

            for (int i = 0; i < modelo.getRowCount(); i++) {
                String nome = modelo.getValueAt(i, 0).toString().toLowerCase();
                String matricula = modelo.getValueAt(i, 2).toString().toLowerCase();
                if (nome.contains(busca) || matricula.contains(busca)) {
                    tabela.setRowSelectionInterval(i, i);
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Aluno não encontrado!");
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
