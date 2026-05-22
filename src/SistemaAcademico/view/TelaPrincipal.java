package SistemaAcademico.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.MaskFormatter;

import SistemaAcademico.dao.CursoDAO;
import SistemaAcademico.dao.DadosPessoaisDAO;
import SistemaAcademico.dao.NotasEFaltasDAO;
import SistemaAcademico.model.Curso;
import SistemaAcademico.model.DadosPessoais;
import SistemaAcademico.model.NotasEFaltas;

public class TelaPrincipal extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final Color BORDA_AZUL = new Color(122, 166, 220);
    private static final Font FONTE = new Font("Arial", Font.PLAIN, 18);
    private static final Font FONTE_LABEL = new Font("Arial", Font.PLAIN, 16);

    private final DadosPessoaisDAO dadosDAO = new DadosPessoaisDAO();
    private final CursoDAO cursoDAO = new CursoDAO();
    private final NotasEFaltasDAO notasDAO = new NotasEFaltasDAO();
    private final JTabbedPane abas = new JTabbedPane(JTabbedPane.TOP);

    private JTextField txtRgm;
    private JTextField txtNome;
    private JFormattedTextField txtDataNascimento;
    private JFormattedTextField txtCpf;
    private JTextField txtEmail;
    private JTextField txtEndereco;
    private JTextField txtMunicipio;
    private JComboBox<String> cbUf;
    private JFormattedTextField txtCelular;

    private JComboBox<String> cbCurso;
    private JComboBox<String> cbCampus;
    private JRadioButton rbMatutino;
    private JRadioButton rbVespertino;
    private JRadioButton rbNoturno;

    private JTextField txtNotasRgm;
    private JTextField txtNotasNome;
    private JTextField txtNotasCurso;
    private JComboBox<String> cbDisciplina;
    private JComboBox<String> cbSemestre;
    private JTextField txtNota;
    private JTextField txtFaltas;

    private JLabel lblBoletim;
    private DefaultTableModel boletimModel;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    TelaPrincipal frame = new TelaPrincipal();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public TelaPrincipal() throws Exception {
        setTitle("Sistema de Cadastro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 540, 405);
        setResizable(false);
        getContentPane().setLayout(null);
        setJMenuBar(criarMenu());

        abas.setBounds(10, 38, 514, 280);
        getContentPane().add(abas);

        abas.addTab("Dados Pessoais", null, criarAbaDadosPessoais(), null);
        abas.addTab("Curso", null, criarAbaCurso(), null);
        abas.addTab("Notas e Faltas", null, criarAbaNotasEFaltas(), null);
        abas.addTab("Boletim", null, criarAbaBoletim(), null);
    }

    private JMenuBar criarMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuAluno = new JMenu("Aluno");
        menuBar.add(menuAluno);
        menuAluno.add(item("Salvar", KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                salvarAluno();
            }
        }));
        menuAluno.add(item("Alterar", 0, 0, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                alterarAluno();
            }
        }));
        menuAluno.add(item("Consultar", 0, 0, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                consultarAluno();
            }
        }));
        menuAluno.add(item("Excluir", 0, 0, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                excluirAluno();
            }
        }));
        menuAluno.add(new JSeparator());
        menuAluno.add(item("Sair", KeyEvent.VK_R, InputEvent.SHIFT_DOWN_MASK, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        }));

        JMenu menuNotas = new JMenu("Notas e Faltas");
        menuBar.add(menuNotas);
        menuNotas.add(item("Salvar", 0, 0, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                salvarNotas();
            }
        }));
        menuNotas.add(item("Alterar", KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                salvarNotas();
            }
        }));
        menuNotas.add(item("Excluir", 0, 0, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                excluirNotas();
            }
        }));
        menuNotas.add(item("Consultar", 0, 0, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                consultarNotas();
            }
        }));

        JMenu menuAjuda = new JMenu("Ajuda");
        menuBar.add(menuAjuda);
        menuAjuda.add(item("Sobre", 0, 0, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Sistema Acadêmico\nJava Swing + MySQL");
            }
        }));
        return menuBar;
    }

    private JMenuItem item(String texto, int tecla, int modificador, ActionListener listener) {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(listener);
        if (tecla != 0) {
            item.setAccelerator(KeyStroke.getKeyStroke(tecla, modificador));
        }
        return item;
    }

    private JPanel criarAbaDadosPessoais() throws Exception {
        JPanel panel = painel();
        txtRgm = new JTextField();
        txtNome = new JTextField();
        txtDataNascimento = campoFormatado("##/##/####");
        txtCpf = campoFormatado("###.###.###-##");
        txtEmail = new JTextField();
        txtEndereco = new JTextField();
        txtMunicipio = new JTextField();
        cbUf = new JComboBox<String>();
        cbUf.setModel(new DefaultComboBoxModel<String>(new String[] {"", "AC", "AL", "AP", "AM", "BA", "CE", "DF",
                "ES", "GO", "MA", "MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR",
                "SC", "SP", "SE", "TO"}));
        txtCelular = campoFormatado("(##)#####-####");

        // RGM: apenas números, máximo 12 dígitos
        aplicarFiltro(txtRgm, new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                String novo = string.replaceAll("[^0-9]", "");
                if (fb.getDocument().getLength() + novo.length() <= 12) {
                    super.insertString(fb, offset, novo, attr);
                }
            }
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                String novo = text == null ? "" : text.replaceAll("[^0-9]", "");
                int tamanhoAtual = fb.getDocument().getLength() - length;
                if (tamanhoAtual + novo.length() <= 12) {
                    super.replace(fb, offset, length, novo, attrs);
                }
            }
        });

        // Nome: apenas letras, espaços e acentos
        aplicarFiltro(txtNome, filtroApenasLetras());

        // Município: apenas letras, espaços e acentos
        aplicarFiltro(txtMunicipio, filtroApenasLetras());

        label(panel, "RGM", 12, 17, 60, 25);
        campo(panel, txtRgm, 68, 14, 110, 29);
        label(panel, "Nome", 193, 17, 55, 25);
        campo(panel, txtNome, 248, 14, 236, 29);
        label(panel, "Data de Nascimento", 12, 59, 150, 25);
        campo(panel, txtDataNascimento, 165, 56, 110, 29);
        label(panel, "CPF", 310, 59, 40, 25);
        campo(panel, txtCpf, 345, 56, 140, 29);
        label(panel, "Email", 12, 111, 60, 25);
        campo(panel, txtEmail, 68, 108, 416, 29);
        label(panel, "End.", 12, 154, 60, 25);
        campo(panel, txtEndereco, 68, 151, 416, 29);
        label(panel, "Município", 12, 200, 85, 25);
        campo(panel, txtMunicipio, 88, 197, 112, 29);
        label(panel, "UF", 210, 200, 28, 25);
        campo(panel, cbUf, 235, 197, 70, 29);   // ← largura 70 para mostrar a sigla
        label(panel, "Celular", 315, 200, 62, 25);
        campo(panel, txtCelular, 375, 197, 110, 29);
        return panel;
    }

    private JPanel criarAbaCurso() {
        JPanel panel = painel();
        cbCurso = new JComboBox<String>();
        cbCurso.setModel(new DefaultComboBoxModel<String>(new String[] {"Analise e Desenvolvimento de Sistemas",
                "Ciência da Computação", "Engenharia de Software", "Sistemas de Informação"}));
        cbCampus = new JComboBox<String>();
        cbCampus.setModel(new DefaultComboBoxModel<String>(new String[] {"Tatuapé", "Villa-Lobos", "São Miguel",
                "Liberdade", "Itaquera", "Guaianazes"}));
        rbMatutino = new JRadioButton("Matutino");
        rbVespertino = new JRadioButton("Vespertino");
        rbNoturno = new JRadioButton("Noturno", true);
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbMatutino);
        grupo.add(rbVespertino);
        grupo.add(rbNoturno);

        label(panel, "Curso", 12, 17, 70, 25);
        campo(panel, cbCurso, 98, 14, 382, 29);
        label(panel, "Campus", 12, 61, 75, 25);
        campo(panel, cbCampus, 98, 58, 382, 29);
        label(panel, "Período", 12, 110, 80, 25);
        radio(panel, rbMatutino, 100, 106, 105, 30);
        radio(panel, rbVespertino, 220, 106, 120, 30);
        radio(panel, rbNoturno, 355, 106, 100, 30);

        botoes(panel, new JButton[] {
                botao(IconFactory.power(), "Sair", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        System.exit(0);
                    }
                }),
                botao(IconFactory.save(), "Salvar curso", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        salvarCurso();
                    }
                }),
                botao(IconFactory.folder(), "Consultar curso", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        consultarCurso();
                    }
                }),
                botao(IconFactory.box(), "Alterar curso", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        salvarCurso();
                    }
                }),
                botao(IconFactory.javaIcon(), "Limpar", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        limparCurso();
                    }
                })
        }, 22, 164);
        return panel;
    }

    private JPanel criarAbaNotasEFaltas() {
        JPanel panel = painel();
        txtNotasRgm = new JTextField();
        txtNotasNome = new JTextField("deverá mostrar o nome do aluno");
        txtNotasNome.setEditable(false);
        txtNotasCurso = new JTextField("deverá mostrar o curso do aluno");
        txtNotasCurso.setEditable(false);
        cbDisciplina = new JComboBox<String>();
        cbDisciplina.setModel(new DefaultComboBoxModel<String>(new String[] {"Programação Orientada a Objetos",
                "Banco de Dados", "Engenharia de Software", "Estrutura de Dados", "Programação Web"}));
        cbSemestre = new JComboBox<String>();
        cbSemestre.setModel(new DefaultComboBoxModel<String>(new String[] {"2020-1", "2020-2", "2021-1", "2021-2",
                "2022-1", "2022-2", "2023-1", "2023-2", "2024-1", "2024-2"}));
        txtNota = new JTextField();
        txtFaltas = new JTextField();
        
     // Nota: apenas números e vírgula/ponto, limite 0 a 10
        aplicarFiltro(txtNota, new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (notaValida(fb.getDocument().getText(0, fb.getDocument().getLength()), offset, 0, string))
                    super.insertString(fb, offset, string, attr);
            }
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (notaValida(fb.getDocument().getText(0, fb.getDocument().getLength()), offset, length, text))
                    super.replace(fb, offset, length, text, attrs);
            }
            private boolean notaValida(String atual, int offset, int length, String novo) {
                if (novo == null) return true;
                if (!novo.matches("[0-9.,]*")) return false;       // bloqueia letras
                String resultado = atual.substring(0, offset) + novo + atual.substring(offset + length);
                resultado = resultado.replace(",", ".");
                if (resultado.indexOf('.') != resultado.lastIndexOf('.')) return false; // só 1 ponto decimal
                try {
                    if (!resultado.isEmpty() && !resultado.equals(".")) {
                        double valor = Double.parseDouble(resultado);
                        if (valor > 10.0) return false;            // bloqueia acima de 10
                    }
                } catch (NumberFormatException e) {
                    return false;
                }
                return true;
            }
        });

        // Faltas: apenas inteiros não negativos
        aplicarFiltro(txtFaltas, new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (string != null && string.matches("[0-9]*"))
                    super.insertString(fb, offset, string, attr);
            }
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (text != null && !text.matches("[0-9]*")) return;
                super.replace(fb, offset, length, text, attrs);
            }
        });

        label(panel, "RGM", 16, 17, 55, 25);
        campo(panel, txtNotasRgm, 68, 14, 110, 29);
        campo(panel, txtNotasNome, 190, 14, 309, 29);
        campo(panel, txtNotasCurso, 12, 52, 487, 29);
        label(panel, "Disciplina", 16, 101, 85, 25);
        campo(panel, cbDisciplina, 94, 98, 405, 29);
        label(panel, "Semestre", 16, 143, 80, 25);
        campo(panel, cbSemestre, 94, 140, 91, 29);
        label(panel, "Nota", 260, 143, 45, 25);
        campo(panel, txtNota, 307, 140, 55, 29);
        label(panel, "Faltas", 386, 143, 55, 25);
        campo(panel, txtFaltas, 430, 140, 78, 29);

        botoes(panel, new JButton[] {
                botao(IconFactory.folder(), "Carregar aluno", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        carregarAlunoNotas();
                    }
                }),
                botao(IconFactory.save(), "Salvar notas", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        salvarNotas();
                    }
                }),
                botao(IconFactory.box(), "Consultar notas", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        consultarNotas();
                    }
                }),
                botao(IconFactory.javaIcon(), "Boletim", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        gerarBoletim();
                    }
                }),
                botao(IconFactory.power(), "Excluir notas", new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        excluirNotas();
                    }
                })
        }, 26, 176);
        return panel;
    }

    private JPanel criarAbaBoletim() {
        JPanel panel = painel();
        lblBoletim = new JLabel("Informe um RGM e clique em Boletim.");
        lblBoletim.setFont(FONTE_LABEL);
        lblBoletim.setBounds(12, 14, 492, 28);
        panel.add(lblBoletim);

        boletimModel = new DefaultTableModel(new Object[] {"Semestre", "Disciplina", "Nota", "Faltas", "Situação"}, 0);
        JTable tabela = new JTable(boletimModel);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(12, 54, 492, 188);
        panel.add(scroll);
        return panel;
    }

    private JPanel painel() {
        JPanel panel = new JPanel(null);
        panel.setBorder(javax.swing.BorderFactory.createLineBorder(BORDA_AZUL));
        return panel;
    }

    private void label(JPanel panel, String texto, int x, int y, int largura, int altura) {
        JLabel label = new JLabel(texto);
        label.setFont(FONTE_LABEL);
        label.setBounds(x, y, largura, altura);
        panel.add(label);
    }

    private void campo(JPanel panel, Component component, int x, int y, int largura, int altura) {
        component.setFont(FONTE);
        component.setBounds(x, y, largura, altura);
        panel.add(component);
    }

    private void radio(JPanel panel, JRadioButton radio, int x, int y, int largura, int altura) {
        radio.setFont(FONTE);
        radio.setOpaque(false);
        radio.setBounds(x, y, largura, altura);
        panel.add(radio);
    }

    private JFormattedTextField campoFormatado(String mascara) throws Exception {
        MaskFormatter formatter = new MaskFormatter(mascara);
        formatter.setPlaceholderCharacter(' ');
        return new JFormattedTextField(formatter);
    }

    private JButton botao(Icon icon, String tooltip, ActionListener listener) {
        JButton button = new JButton(icon);
        button.setToolTipText(tooltip);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.addActionListener(listener);
        return button;
    }

    private void botoes(JPanel panel, JButton[] botoes, int x, int y) {
        for (int i = 0; i < botoes.length; i++) {
            botoes[i].setBounds(x + (i * 95), y, 75, 70);
            panel.add(botoes[i]);
        }
    }

    private void salvarAluno() {
        try {
            DadosPessoais dados = lerDados();
            if (dadosDAO.existe(dados.getRgm())) {
                mensagem("Já existe aluno com esse RGM. Use Alterar.");
                return;
            }
            dadosDAO.salvar(dados);
            mensagem("Aluno salvo com sucesso.");
        } catch (Exception e) {
            erro(e);
        }
    }

    private void alterarAluno() {
        try {
            DadosPessoais dados = lerDados();
            dadosDAO.alterar(dados);
            mensagem("Aluno alterado com sucesso.");
        } catch (Exception e) {
            erro(e);
        }
    }

    private void consultarAluno() {
        try {
            String rgm = texto(txtRgm);
            validar(rgm.length() > 0, "Informe o RGM.");
            DadosPessoais dados = dadosDAO.consultar(rgm);
            validar(dados != null, "Aluno não encontrado.");
            preencherDados(dados);
            Curso curso = cursoDAO.consultar(rgm);
            if (curso != null) {
                preencherCurso(curso);
            }
            mensagem("Consulta realizada.");
        } catch (Exception e) {
            erro(e);
        }
    }

    private void excluirAluno() {
        try {
            String rgm = texto(txtRgm);
            validar(rgm.length() > 0, "Informe o RGM.");
            int opcao = JOptionPane.showConfirmDialog(this,
                    "Excluir o aluno e todas as notas/faltas?", "Confirmação", JOptionPane.YES_NO_OPTION);
            if (opcao == JOptionPane.YES_OPTION) {
                dadosDAO.excluir(rgm);
                limparTudo();
                mensagem("Aluno excluído com sucesso.");
            }
        } catch (Exception e) {
            erro(e);
        }
    }

    private void salvarCurso() {
        try {
            String rgm = texto(txtRgm);
            validar(rgm.length() > 0, "Informe o RGM na aba Dados Pessoais.");
            validar(dadosDAO.existe(rgm), "Cadastre o aluno antes de salvar o curso.");
            cursoDAO.salvarOuAlterar(new Curso(rgm, selecionado(cbCurso), selecionado(cbCampus), periodo()));
            mensagem("Curso salvo com sucesso.");
        } catch (Exception e) {
            erro(e);
        }
    }

    private void consultarCurso() {
        try {
            String rgm = texto(txtRgm);
            validar(rgm.length() > 0, "Informe o RGM na aba Dados Pessoais.");
            Curso curso = cursoDAO.consultar(rgm);
            validar(curso != null, "Curso não encontrado.");
            preencherCurso(curso);
            mensagem("Curso carregado.");
        } catch (Exception e) {
            erro(e);
        }
    }

    private void salvarNotas() {
        try {
            NotasEFaltas notas = lerNotas();
            validar(dadosDAO.existe(notas.getRgm()), "Cadastre o aluno antes de salvar notas.");
            notasDAO.salvarOuAlterar(notas);
            gerarBoletim();
            mensagem("Notas e faltas salvas.");
        } catch (Exception e) {
            erro(e);
        }
    }

    private void consultarNotas() {
        try {
            String rgm = texto(txtNotasRgm);
            validar(rgm.length() > 0, "Informe o RGM.");
            NotasEFaltas notas = notasDAO.consultar(rgm, selecionado(cbDisciplina), selecionado(cbSemestre));
            validar(notas != null, "Notas e faltas não encontradas.");
            txtNota.setText(String.valueOf(notas.getNota()).replace(".", ","));
            txtFaltas.setText(String.valueOf(notas.getFaltas()));
            carregarAlunoNotas();
        } catch (Exception e) {
            erro(e);
        }
    }

    private void excluirNotas() {
        try {
            String rgm = texto(txtNotasRgm);
            validar(rgm.length() > 0, "Informe o RGM.");
            notasDAO.excluir(rgm, selecionado(cbDisciplina), selecionado(cbSemestre));
            txtNota.setText("");
            txtFaltas.setText("");
            gerarBoletim();
            mensagem("Notas e faltas excluídas.");
        } catch (Exception e) {
            erro(e);
        }
    }

    private void carregarAlunoNotas() {
        try {
            String rgm = texto(txtNotasRgm);
            if (rgm.length() == 0) {
                rgm = texto(txtRgm);
                txtNotasRgm.setText(rgm);
            }
            validar(rgm.length() > 0, "Informe o RGM.");
            DadosPessoais dados = dadosDAO.consultar(rgm);
            validar(dados != null, "Aluno não encontrado.");
            txtNotasNome.setText(dados.getNome());
            Curso curso = cursoDAO.consultar(rgm);
            txtNotasCurso.setText(curso == null ? "" : curso.getCurso());
        } catch (Exception e) {
            erro(e);
        }
    }

    private void gerarBoletim() {
        try {
            String rgm = texto(txtNotasRgm);
            if (rgm.length() == 0) {
                rgm = texto(txtRgm);
            }
            validar(rgm.length() > 0, "Informe o RGM.");
            DadosPessoais dados = dadosDAO.consultar(rgm);
            validar(dados != null, "Aluno não encontrado.");
            Curso curso = cursoDAO.consultar(rgm);
            List<NotasEFaltas> lista = notasDAO.listar(rgm);
            boletimModel.setRowCount(0);
            for (NotasEFaltas notas : lista) {
                String situacao = notas.getNota() >= 6.0 && notas.getFaltas() <= 20 ? "Aprovado" : "Verificar";
                boletimModel.addRow(new Object[] {notas.getSemestre(), notas.getDisciplina(),
                        notas.getNota(), notas.getFaltas(), situacao});
            }
            lblBoletim.setText("RGM: " + dados.getRgm() + " | Nome: " + dados.getNome()
                    + " | Curso: " + (curso == null ? "" : curso.getCurso()));
            abas.setSelectedIndex(3);
        } catch (Exception e) {
            erro(e);
        }
    }

    private DadosPessoais lerDados() {
        DadosPessoais dados = new DadosPessoais();
        dados.setRgm(texto(txtRgm));
        dados.setNome(texto(txtNome));
        dados.setDataDeNascimento(texto(txtDataNascimento));
        dados.setCpf(texto(txtCpf));
        dados.setEmail(texto(txtEmail));
        dados.setEndereco(texto(txtEndereco));
        dados.setMunicipio(texto(txtMunicipio));
        dados.setUf(selecionado(cbUf));
        dados.setTelefone(texto(txtCelular));
        validar(dados.getRgm().length() > 0, "Informe o RGM.");
        validar(dados.getNome().length() > 0, "Informe o nome.");
        validar(preenchido(dados.getDataDeNascimento()), "Informe a data de nascimento.");
        validar(preenchido(dados.getCpf()), "Informe o CPF.");
        validar(preenchido(dados.getTelefone()), "Informe o celular.");
        return dados;
    }

    private NotasEFaltas lerNotas() {
        String notaTexto = texto(txtNota).replace(",", ".");
        String faltasTexto = texto(txtFaltas);

        validar(notaTexto.length() > 0, "Informe a nota (0 a 10).");
        validar(faltasTexto.length() > 0, "Informe o número de faltas.");

        double nota;
        int faltas;

        try {
            nota = Double.parseDouble(notaTexto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Nota inválida. Use apenas números (ex: 7 ou 7,5).");
        }

        try {
            faltas = Integer.parseInt(faltasTexto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Faltas inválidas. Use apenas números inteiros.");
        }

        validar(nota >= 0 && nota <= 10, "A nota deve estar entre 0 e 10.");
        validar(faltas >= 0, "Faltas não pode ser negativo.");

        NotasEFaltas notas = new NotasEFaltas();
        notas.setRgm(texto(txtNotasRgm));
        notas.setDisciplina(selecionado(cbDisciplina));
        notas.setSemestre(selecionado(cbSemestre));
        notas.setNota(nota);
        notas.setFaltas(faltas);

        validar(notas.getRgm().length() > 0, "Informe o RGM.");
        return notas;
    }

    private void preencherDados(DadosPessoais dados) {
        txtRgm.setText(dados.getRgm());
        txtNome.setText(dados.getNome());
        txtDataNascimento.setText(dados.getDataDeNascimento());
        txtCpf.setText(dados.getCpf());
        txtEmail.setText(dados.getEmail());
        txtEndereco.setText(dados.getEndereco());
        txtMunicipio.setText(dados.getMunicipio());
        cbUf.setSelectedItem(dados.getUf());
        txtCelular.setText(dados.getTelefone());
        txtNotasRgm.setText(dados.getRgm());
        txtNotasNome.setText(dados.getNome());
    }

    private void preencherCurso(Curso curso) {
        cbCurso.setSelectedItem(curso.getCurso());
        cbCampus.setSelectedItem(curso.getCampus());
        rbMatutino.setSelected("Matutino".equals(curso.getPeriodo()));
        rbVespertino.setSelected("Vespertino".equals(curso.getPeriodo()));
        rbNoturno.setSelected("Noturno".equals(curso.getPeriodo()));
        txtNotasCurso.setText(curso.getCurso());
    }

    private void limparCurso() {
        cbCurso.setSelectedIndex(0);
        cbCampus.setSelectedIndex(0);
        rbNoturno.setSelected(true);
    }

    private void limparTudo() {
        txtRgm.setText("");
        txtNome.setText("");
        txtDataNascimento.setValue(null);
        txtCpf.setValue(null);
        txtEmail.setText("");
        txtEndereco.setText("");
        txtMunicipio.setText("");
        cbUf.setSelectedIndex(0);
        txtCelular.setValue(null);
        txtNotasRgm.setText("");
        txtNotasNome.setText("deverá mostrar o nome do aluno");
        txtNotasCurso.setText("deverá mostrar o curso do aluno");
        txtNota.setText("");
        txtFaltas.setText("");
        boletimModel.setRowCount(0);
        lblBoletim.setText("Informe um RGM e clique em Boletim.");
        limparCurso();
    }

    private String periodo() {
        if (rbMatutino.isSelected()) return "Matutino";
        if (rbVespertino.isSelected()) return "Vespertino";
        return "Noturno";
    }

    private String texto(JTextField field) {
        return field.getText() == null ? "" : field.getText().trim();
    }

    private String selecionado(JComboBox<String> combo) {
        Object item = combo.getSelectedItem();
        return item == null ? "" : item.toString();
    }

    private boolean preenchido(String valor) {
        return valor != null && valor.indexOf(' ') < 0 && valor.replaceAll("[^0-9]", "").length() > 0;
    }

    private void validar(boolean condicao, String mensagem) {
        if (!condicao) throw new IllegalArgumentException(mensagem);
    }

    private void mensagem(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Sistema Acadêmico", JOptionPane.INFORMATION_MESSAGE);
    }

    private void erro(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    // ── Helpers de validação de entrada ──────────────────────────────────────

    private void aplicarFiltro(JTextField campo, DocumentFilter filtro) {
        ((AbstractDocument) campo.getDocument()).setDocumentFilter(filtro);
    }

    /**
     * Permite apenas letras (incluindo acentuadas) e espaços.
     * Bloqueia números, símbolos e caracteres especiais.
     */
    private DocumentFilter filtroApenasLetras() {
        return new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                    throws BadLocationException {
                if (string != null && string.matches("[\\p{L} ]+")) {
                    super.insertString(fb, offset, string, attr);
                }
            }
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                if (text != null && !text.matches("[\\p{L} ]*")) return;
                super.replace(fb, offset, length, text, attrs);
            }
        };
    }
}