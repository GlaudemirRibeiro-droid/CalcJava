import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane; 

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.event.*; 


public class Calc {

    JFrame janelaPrincipal;
    JPanel painelGrid;
    JTextField visor;

    private double numero1;
    private char operacao;
    private boolean novoNumero;

    private final int MAX_DIGITOS = 15;

    public Calc() {
        janelaPrincipal = new JFrame("Calculadora");
        painelGrid = new JPanel(new GridLayout(4, 4, 5, 5));
        visor = new JTextField();
        novoNumero = true; 

        Color corFundo = new Color(40, 40, 40);
        Color corVisor = new Color(20, 20, 20);
        Color corBotaoNum = new Color(80, 80, 80);
        Color corBotaoOp = new Color(255, 153, 0);
        Color corBotaoClear = new Color(200, 50, 50);
        Color corTexto = Color.WHITE;
        Color corTextoVisor = Color.WHITE;
        Color corBotaoFuncao = new Color(60, 60, 60);

        janelaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaPrincipal.setSize(300, 400);
        janelaPrincipal.setLayout(new BorderLayout(5, 5));
        janelaPrincipal.getContentPane().setBackground(corFundo);
        janelaPrincipal.setResizable(false); 
        
        visor.setEditable(false);
        visor.setHorizontalAlignment(JTextField.RIGHT);
        visor.setFont(new Font("Consolas", Font.BOLD, 32));
        visor.setBackground(corVisor);
        visor.setForeground(corTextoVisor);
        visor.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        AdicionarEventoBotao("7", corBotaoNum, corTexto);
        AdicionarEventoBotao("8", corBotaoNum, corTexto);
        AdicionarEventoBotao("9", corBotaoNum, corTexto);
        AdicionarEventoBotao("/", corBotaoOp, corTexto);

        AdicionarEventoBotao("4", corBotaoNum, corTexto);
        AdicionarEventoBotao("5", corBotaoNum, corTexto);
        AdicionarEventoBotao("6", corBotaoNum, corTexto);
        AdicionarEventoBotao("*", corBotaoOp, corTexto);

        AdicionarEventoBotao("1", corBotaoNum, corTexto);
        AdicionarEventoBotao("2", corBotaoNum, corTexto);
        AdicionarEventoBotao("3", corBotaoNum, corTexto);
        AdicionarEventoBotao("-", corBotaoOp, corTexto);

        AdicionarEventoBotao(".", corBotaoNum, corTexto);
        AdicionarEventoBotao("0", corBotaoNum, corTexto);
        AdicionarEventoBotao("=", corBotaoOp, corTexto);
        AdicionarEventoBotao("+", corBotaoOp, corTexto);

        
        JButton botaoClear = new JButton("C");
        configurarBotaoVisual(botaoClear, corBotaoClear, corTexto);
        botaoClear.addActionListener(e -> processarClear());

        JButton botaoBackspace = new JButton("<-");
        configurarBotaoVisual(botaoBackspace, corBotaoNum, corTexto);
        botaoBackspace.addActionListener(e -> processarBackspace());

        // --- NOVO BOTÃO PRIMO ---
        JButton botaoPrimo = new JButton("Primo");
        configurarBotaoVisual(botaoPrimo, corBotaoFuncao, corTexto);
        botaoPrimo.addActionListener(e -> processarPrimo());


        JPanel painelBotoesTopo = new JPanel(new BorderLayout(8, 8));
        painelBotoesTopo.setBackground(corFundo);
        
        painelBotoesTopo.add(botaoClear, BorderLayout.WEST);
        painelBotoesTopo.add(botaoPrimo, BorderLayout.CENTER);
        painelBotoesTopo.add(botaoBackspace, BorderLayout.EAST);

        JPanel painelGeralBotoes = new JPanel(new BorderLayout(5, 5));
        painelGeralBotoes.setBackground(corFundo);
        painelGeralBotoes.add(painelBotoesTopo, BorderLayout.NORTH);
        painelGeralBotoes.add(painelGrid, BorderLayout.CENTER);

        painelGrid.setBackground(corFundo);

        janelaPrincipal.add(visor, BorderLayout.NORTH);
        janelaPrincipal.add(painelGeralBotoes, BorderLayout.CENTER);

        janelaPrincipal.setFocusable(true);
        janelaPrincipal.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char keyChar = e.getKeyChar();
                int keyCode = e.getKeyCode();

                if (keyChar >= '0' && keyChar <= '9') {
                    processarNumero(String.valueOf(keyChar));
                } else if (keyChar == '.') {
                    processarDecimal();
                } else if (keyChar == '+') {
                    processarOperador("+");
                } else if (keyChar == '-') {
                    processarOperador("-");
                } else if (keyChar == '*') {
                    processarOperador("*");
                } else if (keyChar == '/') {
                    processarOperador("/");
                } else if (keyCode == KeyEvent.VK_ENTER || keyChar == '=') {
                    processarIgual();
                } else if (keyCode == KeyEvent.VK_BACK_SPACE) {
                    processarBackspace();
                } else if (keyCode == KeyEvent.VK_ESCAPE) {
                    processarClear();
                } else if (keyChar == 'p' || keyChar == 'P') {
                    processarPrimo();
                }
            }
        });

        janelaPrincipal.setVisible(true);
        janelaPrincipal.requestFocusInWindow(); 
    }

    private String formatarResultado(double numero) {
        if (numero == (long) numero) {
            return String.valueOf((long) numero);
        } else {
            return String.valueOf(numero);
        }
    }

    private void configurarBotaoVisual(JButton botao, Color corFundo, Color corTexto) {
        botao.setFont(new Font("Tahoma", Font.BOLD, 16));
        botao.setBackground(corFundo);
        botao.setForeground(corTexto);
        botao.setOpaque(true);
        botao.setBorderPainted(false);

        Color corClique;
        if (corFundo.getRed() > 180 || corFundo.getGreen() > 140) {
             corClique = corFundo.darker();
        } else {
             corClique = corFundo.brighter();
        }

        botao.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                botao.setBackground(corClique);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                botao.setBackground(corFundo);
            }
        });
    }

    public void AdicionarEventoBotao(String texto, Color corFundo, Color corTexto){
        JButton botao = new JButton(texto);
        configurarBotaoVisual(botao, corFundo, corTexto);
        
        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String textoBotao = botao.getText();
                
                if(textoBotao.matches("[0-9]")){
                    processarNumero(textoBotao);
                } else if (textoBotao.equals(".")) {
                    processarDecimal();
                } else if (textoBotao.matches("[+\\-*/]")) {
                    processarOperador(textoBotao);
                } else if (textoBotao.equals("=")) {
                    processarIgual();
                }
            }
        });
        painelGrid.add(botao);
    }

    private void processarNumero(String texto) {
        if (novoNumero) {
            visor.setText(texto);
            novoNumero = false;
        } else {
            if (visor.getText().length() < MAX_DIGITOS) {
                visor.setText(visor.getText() + texto);
            }
        }
    }

    private void processarDecimal() {
        if (novoNumero) {
            visor.setText("0.");
            novoNumero = false;
        } else {
            if (!visor.getText().contains(".") && visor.getText().length() < MAX_DIGITOS) {
                visor.setText(visor.getText() + ".");
            }
        }
    }

    private void processarBackspace() {
        String textoAtual = visor.getText();
        if (textoAtual.length() > 0) {
            visor.setText(textoAtual.substring(0, textoAtual.length() - 1));
            if (visor.getText().isEmpty()) {
                novoNumero = true;
            }
        }
    }

    private void processarClear() {
        visor.setText("");
        numero1 = 0;
        operacao = '\0';
        novoNumero = true;
    }

    private void processarOperador(String texto) {
        if (visor.getText().isEmpty()) return; 

        try {
            if (!novoNumero && operacao != '\0') {
                double numero2 = Double.parseDouble(visor.getText());
                switch (operacao) {
                    case '+': numero1 = numero1 + numero2; break;
                    case '-': numero1 = numero1 - numero2; break;
                    case '*': numero1 = numero1 * numero2; break;
                    case '/':
                        if (numero2 == 0) {
                            visor.setText("Erro");
                            novoNumero = true;
                            return;
                        }
                        numero1 = numero1 / numero2;
                        break;
                }
                
            } else {
                numero1 = Double.parseDouble(visor.getText());
            }
            
            operacao = texto.charAt(0);
            novoNumero = true;

        } catch (NumberFormatException ex) {
            visor.setText("Erro");
            novoNumero = true;
        }
    }

    private void processarIgual() {
        if (visor.getText().isEmpty() || operacao == '\0') return;

        try {
            if (operacao != '\0') {
                double numero2 = Double.parseDouble(visor.getText());
                double resultado = 0;

                switch (operacao) {
                    case '+': resultado = numero1 + numero2; break;
                    case '-': resultado = numero1 - numero2; break;
                    case '*': resultado = numero1 * numero2; break;
                    case '/':
                        if (numero2 == 0) {
                            visor.setText("Erro");
                            novoNumero = true;
                            return; 
                        }
                        resultado = numero1 / numero2;
                        break;
                }
                
                visor.setText(formatarResultado(resultado));
                numero1 = resultado;
                operacao = '\0';
                novoNumero = true;
            }
        } catch (NumberFormatException ex) {
            visor.setText("Erro");
            novoNumero = true;
        }
    }

    private boolean isPrimo(long n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    private void processarPrimo() {
        if (visor.getText().isEmpty() || visor.getText().equals("Erro")) {
            return;
        }
        try {
            double valor = Double.parseDouble(visor.getText());
            
            if (valor != (long) valor) {
                JOptionPane.showMessageDialog(janelaPrincipal, 
                    "O teste de primaridade funciona apenas para números inteiros.", 
                    "Não é Inteiro", 
                    JOptionPane.WARNING_MESSAGE);
                janelaPrincipal.requestFocusInWindow();
                return;
            }

            long numeroParaTestar = (long) valor;
            String mensagem;

            if (isPrimo(numeroParaTestar)) {
                mensagem = numeroParaTestar + " é um número PRIMO.";
            } else {
                mensagem = numeroParaTestar + " NÃO é um número primo.";
            }

            JOptionPane.showMessageDialog(janelaPrincipal, 
                mensagem, 
                "Teste se o número é Primo", 
                JOptionPane.INFORMATION_MESSAGE);
            
            janelaPrincipal.requestFocusInWindow();

        } catch (NumberFormatException ex) {
            visor.setText("Erro");
            novoNumero = true;
        }
    }


    public static void main(String[] args) {
        
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
        }

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Calc();
            }
        });
    }
}