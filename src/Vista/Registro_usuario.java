/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vista;

import javax.swing.JOptionPane; // Asegúrate de importar JOptionPane
// Asegúrate de importar tus entidades y DAO:
import proyecto_ronald_concecionario.Usuario; 
import proyecto_ronald_concecionario.Propietario;
import Modelo_dao.Usuario_dao;



/**
 *
 * @author Asus
 */
public class Registro_usuario extends javax.swing.JFrame {
    
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Registro_usuario.class.getName());
    
    
    
    

    /**
     * Creates new form Registro_usuario
     */
    public Registro_usuario() {
        initComponents();
    }
    

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jPasswordField1 = new javax.swing.JPasswordField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Roboto", 2, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Contraseña");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, -1, 30));
        getContentPane().add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 300, 50));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Roboto", 2, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Nombre completo ");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, 30));

        jLabel3.setFont(new java.awt.Font("Roboto", 2, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Direccion");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 230, -1, 30));
        getContentPane().add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 160, 300, 50));

        jPasswordField1.setText("jPasswordField1");
        getContentPane().add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 300, 50));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cedula de ciudadania", "Docuemnto extranjero", "Permiso de embajada", "Registro civil", " " }));
        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 30, -1, -1));
        getContentPane().add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 300, 50));

        jLabel4.setFont(new java.awt.Font("Roboto", 2, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Correo electronico");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, -1, 30));
        getContentPane().add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 260, 300, 50));
        getContentPane().add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 60, 300, 50));

        jLabel5.setFont(new java.awt.Font("Roboto", 2, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Telefono ");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 130, -1, 30));

        jButton1.setBackground(new java.awt.Color(0, 153, 51));
        jButton1.setFont(new java.awt.Font("Roboto", 2, 14)); // NOI18N
        jButton1.setText("Registrarse ");
        jButton1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 240, 50));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Peto.jpg"))); // NOI18N
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 830, 470));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
      // 4. NAVEGACIÓN: ENVIAR A INICIAR SESIÓN
// 1. OBTENER DATOS DE LA VISTA (Usando los nombres asignados por NetBeans)
    String nombreCompleto = jTextField3.getText().trim(); // Nombre Completo
    String correo = jTextField1.getText().trim();         // Correo Electrónico
    String contrasena = new String(jPasswordField1.getPassword()); // Contraseña
    String cedula = jTextField5.getText().trim();          // Cédula (Campo 1)
    String telefono = jTextField2.getText().trim();        // Teléfono (Campo 2)
    String direccion = jTextField4.getText().trim();       // Dirección (Campo 3)
    
    // 2. VALIDACIONES BÁSICAS
    if (nombreCompleto.isEmpty() || correo.isEmpty() || contrasena.isEmpty() || 
        cedula.isEmpty() || telefono.isEmpty() || direccion.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Debe completar todos los campos.", 
                                      "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    if (contrasena.length() < 6) {
        JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 6 caracteres.", 
                                      "Contraseña Débil", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 3. CREAR OBJETOS DE ENTIDAD (POJOs)
    Usuario nuevoUsuario = new Usuario();
    nuevoUsuario.setNombreUsuario(correo); 
    nuevoUsuario.setContrasena(contrasena);

    Propietario nuevoPropietario = new Propietario();
    nuevoPropietario.setCedula(cedula);
    nuevoPropietario.setNombreCompleto(nombreCompleto);
    nuevoPropietario.setTelefono(telefono);
    nuevoPropietario.setDireccion(direccion);

    // 4. LLAMAR AL DAO PARA REGISTRO COMPLETO (Usuario + Propietario)
    Usuario_dao dao = new Usuario_dao();
    boolean exito = dao.registrarUsuarioCompleto(nuevoUsuario, nuevoPropietario);
    
    if (exito) {
        JOptionPane.showMessageDialog(this, "🎉 ¡Registro completo! Ya puedes iniciar sesión.", 
                                      "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
        
        // 5. NAVEGACIÓN: ENVIAR A INICIAR SESIÓN
        try {
            // Esto usa tu clase de Login correcta
            Iniciar_sesion login = new Iniciar_sesion(); 
            login.setVisible(true); 
            this.dispose(); 
        } catch (Exception e) {
             JOptionPane.showMessageDialog(this, "Error al abrir la ventana de Login: " + e.getMessage(), 
                                      "Error de Navegación", JOptionPane.ERROR_MESSAGE);
        }
    } 
    // Si falla, el mensaje de error ya lo muestra el DAO (ej: Cédula/Correo ya existe)

    

    }//GEN-LAST:event_jButton1ActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Registro_usuario().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    // End of variables declaration//GEN-END:variables
}
