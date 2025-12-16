/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.ControllerAgenda;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class ViewCadastrarAgenda extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewCadastrarAgenda.class.getName());

    /**
     * Creates new form ViewCadastrarAgenda
     */
    public ViewCadastrarAgenda() {
        initComponents();
    }

   
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabelCriarAgenda = new javax.swing.JLabel();
        jLabelnNomeCadastro = new javax.swing.JLabel();
        ColocarNomeEmCadastro = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        DigitarData = new javax.swing.JTextField();
        DigitarHorario = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jButtonBotaoSalvarEmCadastro = new javax.swing.JButton();
        jButtonBotaoVoltarParaMenu = new javax.swing.JButton();
        jLabelOqueSeraFeitoCadastro = new javax.swing.JLabel();
        OqueSeraFeito = new javax.swing.JTextField();
        jButtonBotaoEditarEmCadastro = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabelCriarAgenda.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabelCriarAgenda.setForeground(new java.awt.Color(0, 0, 153));
        jLabelCriarAgenda.setText("CRIAR UM AGENDAMENTO");

        jLabelnNomeCadastro.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelnNomeCadastro.setForeground(new java.awt.Color(0, 0, 153));
        jLabelnNomeCadastro.setText("NOME");

        ColocarNomeEmCadastro.setBackground(new java.awt.Color(204, 204, 204));
        ColocarNomeEmCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ColocarNomeEmCadastroActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 153));
        jLabel3.setText("DATA");

        DigitarData.setBackground(new java.awt.Color(204, 204, 204));
        DigitarData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DigitarDataActionPerformed(evt);
            }
        });

        DigitarHorario.setBackground(new java.awt.Color(204, 204, 204));
        DigitarHorario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DigitarHorarioActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 153));
        jLabel4.setText("HORARIO");

        jButtonBotaoSalvarEmCadastro.setBackground(new java.awt.Color(51, 153, 255));
        jButtonBotaoSalvarEmCadastro.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButtonBotaoSalvarEmCadastro.setForeground(new java.awt.Color(255, 255, 255));
        jButtonBotaoSalvarEmCadastro.setText("SALVAR");
        jButtonBotaoSalvarEmCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonBotaoSalvarEmCadastroActionPerformed(evt);
            }
        });

        jButtonBotaoVoltarParaMenu.setBackground(new java.awt.Color(51, 153, 255));
        jButtonBotaoVoltarParaMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonBotaoVoltarParaMenu.setForeground(new java.awt.Color(255, 255, 255));
        jButtonBotaoVoltarParaMenu.setText("MENU");
        jButtonBotaoVoltarParaMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonBotaoVoltarParaMenuActionPerformed(evt);
            }
        });

        jLabelOqueSeraFeitoCadastro.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelOqueSeraFeitoCadastro.setForeground(new java.awt.Color(0, 0, 153));
        jLabelOqueSeraFeitoCadastro.setText("O QUE SERA FEITO?");

        OqueSeraFeito.setBackground(new java.awt.Color(204, 204, 204));

        jButtonBotaoEditarEmCadastro.setBackground(new java.awt.Color(51, 153, 255));
        jButtonBotaoEditarEmCadastro.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButtonBotaoEditarEmCadastro.setForeground(new java.awt.Color(255, 255, 255));
        jButtonBotaoEditarEmCadastro.setText("EDITAR");
        jButtonBotaoEditarEmCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonBotaoEditarEmCadastroActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jButtonBotaoVoltarParaMenu)
                .addGap(11, 11, 11)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 25, Short.MAX_VALUE)
                        .addComponent(jLabelCriarAgenda))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jButtonBotaoSalvarEmCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(82, 82, 82)
                                .addComponent(jButtonBotaoEditarEmCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(ColocarNomeEmCadastro, javax.swing.GroupLayout.DEFAULT_SIZE, 408, Short.MAX_VALUE)
                                .addComponent(jLabelnNomeCadastro)
                                .addComponent(jLabel3)
                                .addComponent(jLabel4)
                                .addComponent(DigitarHorario, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabelOqueSeraFeitoCadastro)
                                .addComponent(DigitarData, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(OqueSeraFeito)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap(75, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(jLabelCriarAgenda))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jButtonBotaoVoltarParaMenu)))
                .addGap(48, 48, 48)
                .addComponent(jLabelnNomeCadastro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ColocarNomeEmCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DigitarData, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DigitarHorario, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelOqueSeraFeitoCadastro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(OqueSeraFeito, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonBotaoSalvarEmCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonBotaoEditarEmCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(93, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonBotaoVoltarParaMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBotaoVoltarParaMenuActionPerformed
        // TODO add your handling code here:
         this.dispose();
        ViewMenuAgenda MenuAgenda = new ViewMenuAgenda();
        MenuAgenda.setVisible(true);
    }//GEN-LAST:event_jButtonBotaoVoltarParaMenuActionPerformed

    private void ColocarNomeEmCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ColocarNomeEmCadastroActionPerformed
        // TODO add your handling code here:
        ColocarNomeEmCadastro.setText("Digite seu nome ");
        
    }//GEN-LAST:event_ColocarNomeEmCadastroActionPerformed

    private void DigitarDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DigitarDataActionPerformed
        // TODO add your handling code here:
        ColocarNomeEmCadastro.setText("  /  /  ");
    }//GEN-LAST:event_DigitarDataActionPerformed

    private void DigitarHorarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DigitarHorarioActionPerformed
        // TODO add your handling code here:
        ColocarNomeEmCadastro.setText("     ");
    }//GEN-LAST:event_DigitarHorarioActionPerformed

    private void jButtonBotaoSalvarEmCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBotaoSalvarEmCadastroActionPerformed
        // TODO add your handling code here:
        String nome = ColocarNomeEmCadastro.getText();
        String data = DigitarData.getText(); // Captura o CPF para passar
        int horario = 0;
        try {
            horario = Integer.parseInt(DigitarHorario.getText());
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "horario inválida. Por favor, digite horario.");
            return;
        }
        ControllerAgenda agenda = new ControllerAgenda();
        
        boolean verifica = agenda.cadastrarAgenda(nome, data, horario);
        
        if(verifica == true){
             javax.swing.JOptionPane.showMessageDialog(this, "Agenda salva com sucesso!");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Falha ao salvar agenda!");
        }
    }//GEN-LAST:event_jButtonBotaoSalvarEmCadastroActionPerformed

    private void jButtonBotaoEditarEmCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBotaoEditarEmCadastroActionPerformed
        // TODO add your handling code here:
        this.dispose();
        ViewEditarAgenda ViewEditarAgenda = new ViewEditarAgenda();
        ViewEditarAgenda.setVisible(true);
    }//GEN-LAST:event_jButtonBotaoEditarEmCadastroActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ViewCadastrarAgenda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewCadastrarAgenda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewCadastrarAgenda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewCadastrarAgenda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ViewCadastrarAgenda().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ColocarNomeEmCadastro;
    private javax.swing.JTextField DigitarData;
    private javax.swing.JTextField DigitarHorario;
    private javax.swing.JTextField OqueSeraFeito;
    private javax.swing.JButton jButtonBotaoEditarEmCadastro;
    private javax.swing.JButton jButtonBotaoSalvarEmCadastro;
    private javax.swing.JButton jButtonBotaoVoltarParaMenu;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabelCriarAgenda;
    private javax.swing.JLabel jLabelOqueSeraFeitoCadastro;
    private javax.swing.JLabel jLabelnNomeCadastro;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
