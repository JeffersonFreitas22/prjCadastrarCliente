import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CadastroCliente extends JFrame {

    private JLabel lblNome;
    private JLabel lblCpf;
    private JLabel lblEmail;
    private JLabel lblTelefone;
    private JLabel lblEndereco;

    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtEmail;
    private JTextField txtTelefone;
    private JTextField txtEndereco;

    private JButton btnCadastrar;
    private JButton btnApagar;

    public CadastroCliente() {

        setTitle("Sistema de Cadastro");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Labels
        lblNome = new JLabel("Nome:");
        lblCpf = new JLabel("CPF:");
        lblEmail = new JLabel("E-mail:");
        lblTelefone = new JLabel("Telefone:");
        lblEndereco = new JLabel("Endereço:");

        // Campos
        txtNome = new JTextField();
        txtCpf = new JTextField();
        txtEmail = new JTextField();
        txtTelefone = new JTextField();
        txtEndereco = new JTextField();

        // Botões
        btnCadastrar = new JButton("Cadastrar");
        btnApagar = new JButton("Apagar");

        // Posicionando as labels
        lblNome.setBounds(30, 25, 100, 25);
        lblCpf.setBounds(30, 65, 100, 25);
        lblEmail.setBounds(30, 105, 100, 25);
        lblTelefone.setBounds(30, 145, 100, 25);
        lblEndereco.setBounds(30, 185, 100, 25);

        // Posicionando os campos
        txtNome.setBounds(120, 25, 270, 25);
        txtCpf.setBounds(120, 65, 270, 25);
        txtEmail.setBounds(120, 105, 270, 25);
        txtTelefone.setBounds(120, 145, 270, 25);
        txtEndereco.setBounds(120, 185, 270, 25);

        // Posicionando os botões
        btnCadastrar.setBounds(120, 240, 120, 30);
        btnApagar.setBounds(270, 240, 120, 30);

        // Adicionando componentes
        add(lblNome);
        add(lblCpf);
        add(lblEmail);
        add(lblTelefone);
        add(lblEndereco);

        add(txtNome);
        add(txtCpf);
        add(txtEmail);
        add(txtTelefone);
        add(txtEndereco);

        add(btnCadastrar);
        add(btnApagar);

        // Ação do botão Cadastrar
        btnCadastrar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String nome = txtNome.getText();
                String cpf = txtCpf.getText();
                String email = txtEmail.getText();
                String telefone = txtTelefone.getText();
                String endereco = txtEndereco.getText();

                String informacoes =
                        "CLIENTE CADASTRADO\n\n"
                        + "Nome: " + nome
                        + "\nCPF: " + cpf
                        + "\nE-mail: " + email
                        + "\nTelefone: " + telefone
                        + "\nEndereço: " + endereco;

                JOptionPane.showMessageDialog(
                        null,
                        informacoes,
                        "Dados do Cliente",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Ação do botão Apagar
        btnApagar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                txtNome.setText("");
                txtCpf.setText("");
                txtEmail.setText("");
                txtTelefone.setText("");
                txtEndereco.setText("");

            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new CadastroCliente();
    }
}