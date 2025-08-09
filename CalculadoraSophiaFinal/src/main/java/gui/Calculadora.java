
//CODIGO ELABORADO EM GRUPO 
//PERGUNTA::: ESSA CLASSE TEM METODOS GETT E SETT PARA AS SUAS PROPRIEDADES???????????/
package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Calculadora extends javax.swing.JFrame {
    private double operando1 = 0; //PRIMEIRO NUMERO
    private String operacao = ""; //OPERAÇAO + - / * 
    private String NumeroSelecionado; //NUMERO ESCOLHIDO PELO USUARIO - ATRAVÉS DE UM BOTAO
    private boolean pontoDecimalAdicionado = false; //METODO PARA SABER SE O NUMERO É DECIMAL OU NÃO 
    
    public Calculadora() {
        initComponents();
        configuraBotoes();
        configurarBotoesOperacoes();
        configuraPontoDecimal();
    }
        
    private void preencheTela(ArrayList <Integer> posicoes){
        //CODIGO CRIADO COM BASE NO CODIGO UTILIZADO NO JOGO DA FORCA
        //preenche O campo de texto jTextField1
        jTextField1.setText(NumeroSelecionado);
    }
    
    private void configuraBotoes() {
        //FUNÇÃO DO METODO: associaR um mesmo ActionListener a vários botões da GUI, evitando fazer 1 por 1
        //quando um botão for clicado, o texto inserido (NUMERO) é adicionado no jTextField1
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String digito = ((javax.swing.JButton) e.getSource()).getText();
                jTextField1.setText(jTextField1.getText() + digito);
            }
        };
        //botões que respondem ao mesmo evento de clique criado
        jButton16.addActionListener(listener);
        jButton12.addActionListener(listener);
        jButton13.addActionListener(listener);
        jButton14.addActionListener(listener);
        jButton7.addActionListener(listener);
        jButton6.addActionListener(listener);
        jButton9.addActionListener(listener);
        jButton1.addActionListener(listener);
        jButton3.addActionListener(listener);
        jButton4.addActionListener(listener);
    }
    
    private void configuraPontoDecimal() {
        ActionListener listenerDecimal = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!pontoDecimalAdicionado) {
                    jTextField1.setText(jTextField1.getText() + ".");
                    pontoDecimalAdicionado = true;
                }
            }
        };       
        jButton17.addActionListener(listenerDecimal);       
    }
    
    private void configurarBotoesOperacoes() {
        //configurando os botões da calculadora
        ActionListener listenerOperacoes = new ActionListener() {
            //ACTIONLISTENER: interface que monitora e responde a eventos de ação, como cliques de botões ou interações de teclado
            //ACTIONLISTENER EM GUI: capturar ações do usuário ---- ActionListener significa "ouvindo um evento de ação"
            //ActionListener -----associado aos botões de operação utilizados em uma calculadora básica(+, -, *, /, ^, %)
            @Override
            public void actionPerformed(ActionEvent e) {
                
                operando1 = Double.parseDouble(jTextField1.getText());//Quando um dos botões da calculador for acionado,pegamoso primeiro nº inserido
                operacao = ((javax.swing.JButton) e.getSource()).getText();//guarda a operação selecionada
                jTextField1.setText("");//limpando o textField para inserir o próximo número
            }
        };

        jButton19.addActionListener(listenerOperacoes);
        jButton15.addActionListener(listenerOperacoes);
        jButton10.addActionListener(listenerOperacoes);
        jButton5.addActionListener(listenerOperacoes);
        jButton11.addActionListener(listenerOperacoes);
        jButton18.addActionListener(listenerOperacoes);

        jButton20.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double segundoNumero = Double.parseDouble(jTextField1.getText());
                double resultado = 0;

                switch (operacao) {
                    case "+": //SOMA
                        resultado = operando1 + segundoNumero;
                        break;
                    case "-"://SUBTRAÇÃO
                        resultado = operando1 - segundoNumero;
                        break;
                    case "*"://MULTIPLICAÇÃO
                        resultado = operando1 * segundoNumero;
                        break;
                    case "/"://DIVISAO
                        if (segundoNumero != 0) {
                            resultado = operando1 / segundoNumero;
                        } else {
                            jTextField1.setText("INVALIDO: Divisão por zero não existe!!!");
                            return;
                        }
                        break;
                    case "^"://POTENCIA DE 2
                        resultado = Math.pow(operando1, 2);
                        break;
                    case "%"://PORCENTAGEM - CALCULA PORCENTAGEM DO PRIMEIRO NUMERO EM RELAÇÃO AO SEGUNDO NUMERO INSERIDO
                        resultado = (operando1 * segundoNumero) / 100;
                        break;
                }
                jTextField1.setText(String.valueOf(resultado));//Exibe o resultado da operação no campo de texto jTextField1.
            }
        });

        jButton8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                operando1 = 0;
                operacao = "";
                jTextField1.setText("");
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jInternalFrame1 = new javax.swing.JInternalFrame();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextArea3 = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        jButton16 = new javax.swing.JButton();
        jButton17 = new javax.swing.JButton();
        jButton18 = new javax.swing.JButton();
        jButton19 = new javax.swing.JButton();
        jButton20 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();

        jInternalFrame1.setVisible(true);

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane2.setViewportView(jTextArea2);

        jTextArea3.setColumns(20);
        jTextArea3.setRows(5);
        jScrollPane3.setViewportView(jTextArea3);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CALCULADORA");

        jButton1.setBackground(new java.awt.Color(0, 102, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("7");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 102, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("C");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cliqueLimpaUltimoOperando(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 102, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("8");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(0, 102, 0));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("9");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 102, 0));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("/");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calculaDivisao(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(0, 102, 0));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("5");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(0, 102, 0));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("4");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(0, 102, 0));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("CE");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cliqueLimpaCalculo(evt);
            }
        });

        jButton9.setBackground(new java.awt.Color(0, 102, 0));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("6");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton10.setBackground(new java.awt.Color(0, 102, 0));
        jButton10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setText("*");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calculaMultiplicacao(evt);
            }
        });

        jButton11.setBackground(new java.awt.Color(0, 102, 0));
        jButton11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("POT2");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calculaPotencia(evt);
            }
        });

        jButton12.setBackground(new java.awt.Color(0, 102, 0));
        jButton12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton12.setForeground(new java.awt.Color(255, 255, 255));
        jButton12.setText("1");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jButton13.setBackground(new java.awt.Color(0, 102, 0));
        jButton13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton13.setForeground(new java.awt.Color(255, 255, 255));
        jButton13.setText("2");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        jButton14.setBackground(new java.awt.Color(0, 102, 0));
        jButton14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton14.setForeground(new java.awt.Color(255, 255, 255));
        jButton14.setText("3");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });

        jButton15.setBackground(new java.awt.Color(0, 102, 0));
        jButton15.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton15.setForeground(new java.awt.Color(255, 255, 255));
        jButton15.setText("-");
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calculaSubtracao(evt);
            }
        });

        jButton16.setBackground(new java.awt.Color(0, 102, 0));
        jButton16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton16.setForeground(new java.awt.Color(255, 255, 255));
        jButton16.setText("0");
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });

        jButton17.setBackground(new java.awt.Color(0, 102, 0));
        jButton17.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton17.setForeground(new java.awt.Color(255, 255, 255));
        jButton17.setText(".");
        jButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cliqueDecimal(evt);
            }
        });

        jButton18.setBackground(new java.awt.Color(0, 102, 0));
        jButton18.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton18.setForeground(new java.awt.Color(255, 255, 255));
        jButton18.setText("%");
        jButton18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calculaPorcentagem(evt);
            }
        });

        jButton19.setBackground(new java.awt.Color(0, 102, 0));
        jButton19.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton19.setForeground(new java.awt.Color(255, 255, 255));
        jButton19.setText("+");
        jButton19.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calculaSoma(evt);
            }
        });

        jButton20.setBackground(new java.awt.Color(0, 102, 0));
        jButton20.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton20.setForeground(new java.awt.Color(255, 255, 255));
        jButton20.setText("=");
        jButton20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cliqueResultado(evt);
            }
        });

        jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 102, 0)));
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoDeTexto(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jButton17, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                                    .addComponent(jButton12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jButton16, javax.swing.GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
                                    .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButton13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton20, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton15, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton19, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(80, 80, 80))
            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jButton1, jButton10, jButton11, jButton12, jButton13, jButton14, jButton15, jButton16, jButton17, jButton18, jButton19, jButton2, jButton20, jButton3, jButton4, jButton5, jButton6, jButton7, jButton8, jButton9});

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1)
                    .addComponent(jButton3)
                    .addComponent(jButton5)
                    .addComponent(jButton4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton8)
                    .addComponent(jButton7)
                    .addComponent(jButton9)
                    .addComponent(jButton10)
                    .addComponent(jButton6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton11)
                    .addComponent(jButton12)
                    .addComponent(jButton13)
                    .addComponent(jButton14)
                    .addComponent(jButton15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton16)
                    .addComponent(jButton19)
                    .addComponent(jButton20)
                    .addComponent(jButton17)
                    .addComponent(jButton18))
                .addGap(23, 23, 23))
        );

        layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jButton1, jButton10, jButton11, jButton12, jButton13, jButton14, jButton15, jButton16, jButton17, jButton18, jButton19, jButton2, jButton20, jButton3, jButton4, jButton5, jButton6, jButton7, jButton8, jButton9});

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonNumeroActionPerformed(java.awt.event.ActionEvent evt) {
        String digito = evt.getActionCommand(); //pega o valor numérico ou símbolo da escolha do usuario
        jTextField1.setText(jTextField1.getText() + digito);//concatenação
        //nesse metodo se o botão "1" for clicado, o valor "1" será adicionado no jTextField1
    }
    
    private void calculaSoma(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculaSoma
        operando1 = Double.parseDouble(jTextField1.getText()); //pega o nº inserido no jTextField1 e armazena como primeiroNumero
        operacao = "+";
        jTextField1.setText("");//ao final, limpa o textField
    }//GEN-LAST:event_calculaSoma

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
    //NUMERO 1
    }//GEN-LAST:event_jButton12ActionPerformed

    private void cliqueLimpaUltimoOperando(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cliqueLimpaUltimoOperando
        //O PRIMEIRO NUMERO É O OPERANDO1
        /* NECESSÁRIO AO METODO:
        1) pegar oq está no jTextField1, converter para double, armazenar tudo como primeiroNumero
        2) pegar o texto no jTextField1 e armazenar na variável textoAtual,verifica se vazio
        3) se não vazio, remover o último caractere*/
               
        operando1 = Double.parseDouble(jTextField1.getText());
        String textoAtual = jTextField1.getText();
                if (!textoAtual.isEmpty()) {
                    jTextField1.setText(textoAtual.substring(0, textoAtual.length() - 1));//remove o último caractere inserido
                }
    }//GEN-LAST:event_cliqueLimpaUltimoOperando

    private void cliqueLimpaCalculo(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cliqueLimpaCalculo
        operando1 = 0; //primeiroNumero = 0
        operacao = "";// a operação anterior é removida : é preciso definir "operacao" como uma string vazia 
        jTextField1.setText("");// limpa o textField
    }//GEN-LAST:event_cliqueLimpaCalculo

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton16ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        //NUMERO 5
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        //NUMERO 6
    }//GEN-LAST:event_jButton9ActionPerformed

    private void cliqueResultado(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cliqueResultado
        // TODO add your handling code here:
    }//GEN-LAST:event_cliqueResultado

    private void calculaMultiplicacao(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculaMultiplicacao
        operando1 = Double.parseDouble(jTextField1.getText());//pega o nº inserido no jTextField1 e armazena como primeiroNumero
        operacao = "*";//calcula multiplicação
        jTextField1.setText("");//ao final, limpa o textField
    }//GEN-LAST:event_calculaMultiplicacao

    private void calculaSubtracao(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculaSubtracao
        operando1 = Double.parseDouble(jTextField1.getText());//pega o nº inserido no jTextField1 e armazena como primeiroNumero
        operacao = "-";//calcula subtração
        jTextField1.setText("");//ao final, limpa o textField
    }//GEN-LAST:event_calculaSubtracao

    private void calculaDivisao(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculaDivisao
        operando1 = Double.parseDouble(jTextField1.getText()); //pega o nº inserido no jTextField1 e armazena como primeiroNumero
        operacao = "/";//calcula divisap
        jTextField1.setText("");//ao final, limpa o textField
    }//GEN-LAST:event_calculaDivisao

    private void calculaPotencia(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculaPotencia
        
        //PARA CALCULAR A POTENCIA DE MODO "FIXO" NA CALCULADORA
        double numero = Double.parseDouble(jTextField1.getText());
        double resultado = Math.pow(numero, 2);
        jTextField1.setText(String.valueOf(resultado));

        //CASO O EXPOENTE PUDESSE SER QUALQUER NUMERO REAL dentro de 0 a 9,O CODIGO ABAIXO SERIA IDEAL
        //primeiroNumero = Double.parseDouble(jTextField1.getText());
        //operacao = "pow";
        //jTextField1.setText("");
    }//GEN-LAST:event_calculaPotencia

    private void calculaPorcentagem(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculaPorcentagem
        operando1 = Double.parseDouble(jTextField1.getText());//captura o nº digitado no textField, armazena como o primeiroNumero 
        operacao = "%";//calcula a porcentagem
        jTextField1.setText("");//ao final, limpa o textField
    }//GEN-LAST:event_calculaPorcentagem

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        //NUMERO 2
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        // //NUMERO 3
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        //NUMERO 4
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        //NUMERO 7
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        //NUMERO 8
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        //NUMERO 9
    }//GEN-LAST:event_jButton4ActionPerformed

    private void cliqueDecimal(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cliqueDecimal
    jTextField1.setText(jTextField1.getText() + ".");
    pontoDecimalAdicionado = true; //true:  indica que um ponto decimal foi adicionado a operação
    }//GEN-LAST:event_cliqueDecimal

    private void campoDeTexto(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoDeTexto
        // TEXTFIELD - MOSTRA OS NUMEROS ESCOLHIDOS PELO USUARIO, OS OPERADORES E O RESULTADO
        //É SEMPRE LIMPADO APÓS UMA AÇÃO
    }//GEN-LAST:event_campoDeTexto
   
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Calculadora().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton17;
    private javax.swing.JButton jButton18;
    private javax.swing.JButton jButton19;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton20;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JTextArea jTextArea3;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}