package vista;

import modelo.*;
import controlador.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ventana extends javax.swing.JFrame {

    private SistemaHotel sistema;
    private JTable tablaHabitaciones;
    private JTable tablaHuespedes;
    private JTable tablaReservas;
    private DefaultTableModel modeloHabitaciones;
    private DefaultTableModel modeloHuespedes;
    private DefaultTableModel modeloReservas;

    public ventana() {
        sistema = new SistemaHotel();
        initComponents();
        initCustomComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblNacionalidad = new javax.swing.JPanel();
        txtNombre = new javax.swing.JLabel();
        txtApellido = new javax.swing.JLabel();
        txtEdad = new javax.swing.JLabel();
        txtNacionalidad = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JLabel();
        txtDocumento = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JLabel();
        lblNombre = new javax.swing.JTextField();
        jblApellido = new javax.swing.JTextField();
        lblEdad = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JTextField();
        lblDocumento = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JTextField();
        jTextField1 = new javax.swing.JTextField();
        btnCrearHuesped = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 771, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 545, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Gestión de Habitaciones", jPanel1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 771, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 545, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Gestión de Reservas", jPanel3);

        txtNombre.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtNombre.setText("Nombre");

        txtApellido.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtApellido.setText("Apellido");

        txtEdad.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtEdad.setText("Edad");

        txtNacionalidad.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtNacionalidad.setText("Nacionalidad");

        txtCorreo.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtCorreo.setText("Correo");

        txtDocumento.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtDocumento.setText("Documento");

        txtTelefono.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtTelefono.setText("Telefono");

        lblNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lblNombreActionPerformed(evt);
            }
        });

        jblApellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jblApellidoActionPerformed(evt);
            }
        });

        lblCorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lblCorreoActionPerformed(evt);
            }
        });

        lblDocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lblDocumentoActionPerformed(evt);
            }
        });

        lblTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lblTelefonoActionPerformed(evt);
            }
        });

        btnCrearHuesped.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        btnCrearHuesped.setText("Crear Huesped");
        btnCrearHuesped.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearHuespedActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jLabel4.setText("Creacion De Nuevo Huesped");

        btnBuscar.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnEliminar.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        btnEliminar.setText("Eliminar");

        btnActualizar.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout lblNacionalidadLayout = new javax.swing.GroupLayout(lblNacionalidad);
        lblNacionalidad.setLayout(lblNacionalidadLayout);
        lblNacionalidadLayout.setHorizontalGroup(
            lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lblNacionalidadLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lblNacionalidadLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(lblNacionalidadLayout.createSequentialGroup()
                        .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(lblNacionalidadLayout.createSequentialGroup()
                                .addComponent(txtTelefono)
                                .addGap(18, 18, 18)
                                .addComponent(lblTelefono))
                            .addGroup(lblNacionalidadLayout.createSequentialGroup()
                                .addComponent(txtDocumento)
                                .addGap(18, 18, 18)
                                .addComponent(lblDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lblNacionalidadLayout.createSequentialGroup()
                                .addComponent(txtNombre)
                                .addGap(18, 18, 18)
                                .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lblNacionalidadLayout.createSequentialGroup()
                                .addComponent(txtApellido)
                                .addGap(18, 18, 18)
                                .addComponent(jblApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lblNacionalidadLayout.createSequentialGroup()
                                .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, lblNacionalidadLayout.createSequentialGroup()
                                        .addComponent(txtEdad)
                                        .addGap(18, 18, 18)
                                        .addComponent(lblEdad))
                                    .addComponent(txtNacionalidad))
                                .addGap(18, 18, 18)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lblNacionalidadLayout.createSequentialGroup()
                                .addComponent(txtCorreo)
                                .addGap(18, 18, 18)
                                .addComponent(lblCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 309, Short.MAX_VALUE)
                        .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnActualizar)
                            .addComponent(btnCrearHuesped)
                            .addComponent(btnBuscar)
                            .addComponent(btnEliminar))
                        .addGap(87, 87, 87))))
        );
        lblNacionalidadLayout.setVerticalGroup(
            lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblNacionalidadLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre)
                    .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCrearHuesped))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtApellido)
                    .addComponent(jblApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizar))
                .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lblNacionalidadLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtEdad)
                            .addComponent(lblEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNacionalidad)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19)
                        .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCorreo)
                            .addComponent(lblCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtDocumento)
                            .addComponent(lblDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(lblNacionalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTelefono)
                            .addComponent(lblTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(lblNacionalidadLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBuscar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminar)))
                .addContainerGap(186, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestión de Huéspedes", lblNacionalidad);

        jLabel1.setText("HOTEL LO QUE QUIERA");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
            .addGroup(layout.createSequentialGroup()
                .addGap(290, 290, 290)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 575, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lblNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lblNombreActionPerformed

    private void jblApellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jblApellidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jblApellidoActionPerformed

    private void lblCorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lblCorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lblCorreoActionPerformed

    private void lblDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lblDocumentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lblDocumentoActionPerformed

    private void lblTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lblTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lblTelefonoActionPerformed

    private void btnCrearHuespedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearHuespedActionPerformed
        CrearHuesped();
    }//GEN-LAST:event_btnCrearHuespedActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarActionPerformed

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
            java.util.logging.Logger.getLogger(ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ventana().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCrearHuesped;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jblApellido;
    private javax.swing.JTextField lblCorreo;
    private javax.swing.JTextField lblDocumento;
    private javax.swing.JTextField lblEdad;
    private javax.swing.JPanel lblNacionalidad;
    private javax.swing.JTextField lblNombre;
    private javax.swing.JTextField lblTelefono;
    private javax.swing.JLabel txtApellido;
    private javax.swing.JLabel txtCorreo;
    private javax.swing.JLabel txtDocumento;
    private javax.swing.JLabel txtEdad;
    private javax.swing.JLabel txtNacionalidad;
    private javax.swing.JLabel txtNombre;
    private javax.swing.JLabel txtTelefono;
    // End of variables declaration//GEN-END:variables

private void initCustomComponents() {
        // --- Tablas ---
        String[] colHabitaciones = {"Número", "Tipo", "Precio Final", "Disponible"};
        modeloHabitaciones = new DefaultTableModel(colHabitaciones, 0);
        tablaHabitaciones = new JTable(modeloHabitaciones);

        String[] colHuespedes = {"Documento", "Nombre", "Nacionalidad", "Teléfono"};
        modeloHuespedes = new DefaultTableModel(colHuespedes, 0);
        tablaHuespedes = new JTable(modeloHuespedes);

        String[] colReservas = {"ID Reserva", "Huésped", "Habitación", "Ingreso", "Salida", "Costo"};
        modeloReservas = new DefaultTableModel(colReservas, 0);
        tablaReservas = new JTable(modeloReservas);

        // --- Panel Habitaciones (jPanel1) ---
        jPanel1.setLayout(new BorderLayout());
        JPanel panelBotonesHab = new JPanel();
        JButton btnCrearHab = new JButton("Crear Habitación");
        JButton btnEliminarHab = new JButton("Eliminar Habitación");
        panelBotonesHab.add(btnCrearHab);
        panelBotonesHab.add(btnEliminarHab);
        jPanel1.add(new JScrollPane(tablaHabitaciones), BorderLayout.CENTER);
        jPanel1.add(panelBotonesHab, BorderLayout.SOUTH);

        // --- Panel Reservas (jPanel3) ---
        jPanel3.setLayout(new BorderLayout());
        JPanel panelBotonesRes = new JPanel();
        JButton btnCrearRes = new JButton("Crear Reserva");
        JButton btnCancelarRes = new JButton("Cancelar Reserva");
        panelBotonesRes.add(btnCrearRes);
        panelBotonesRes.add(btnCancelarRes);
        jPanel3.add(new JScrollPane(tablaReservas), BorderLayout.CENTER);
        jPanel3.add(panelBotonesRes, BorderLayout.SOUTH);

        // --- Agregar tabla a Huéspedes ---
        // Se agregará un botón para ver los huéspedes ya que el layout es estricto
        JButton btnVerHuespedes = new JButton("Ver Tabla Huéspedes");
        btnVerHuespedes.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnVerHuespedes.setBounds(500, 300, 200, 30);
        btnVerHuespedes.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, new JScrollPane(tablaHuespedes), "Lista de Huéspedes", JOptionPane.PLAIN_MESSAGE);
        });
        lblNacionalidad.add(btnVerHuespedes); // Se añade aunque puede no verse ideal en null/group layout, usaremos popups.

        // --- Eventos de Habitaciones ---
        btnCrearHab.addActionListener(e -> {
            String[] tipos = {"Simple", "Doble", "Suite"};
            int tipo = JOptionPane.showOptionDialog(this, "Seleccione el tipo", "Nueva Habitación", 
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);
            if (tipo == -1) return;
            
            String num = JOptionPane.showInputDialog(this, "Número de Habitación:");
            if(num == null || num.trim().isEmpty()) return;
            if(sistema.buscarHabitacionPorNumero(num) != null) {
                JOptionPane.showMessageDialog(this, "La habitación ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                String precioStr = JOptionPane.showInputDialog(this, "Precio Base:");
                double precio = Double.parseDouble(precioStr);
                
                Habitacion hab = null;
                if (tipo == 0) {
                    int resp = JOptionPane.showConfirmDialog(this, "¿Tiene vista exterior?", "Simple", JOptionPane.YES_NO_OPTION);
                    hab = new HabitacionSimple(resp == JOptionPane.YES_OPTION, num, precio, true);
                } else if (tipo == 1) {
                    String camasStr = JOptionPane.showInputDialog(this, "Cantidad de camas:");
                    int camas = Integer.parseInt(camasStr);
                    hab = new HabitacionDoble(camas, num, precio, true);
                } else {
                    int resp = JOptionPane.showConfirmDialog(this, "¿Tiene jacuzzi?", "Suite", JOptionPane.YES_NO_OPTION);
                    hab = new Suite(resp == JOptionPane.YES_OPTION, num, precio, true);
                }
                
                sistema.agregarHabitacion(hab);
                actualizarTablaHabitaciones();
                JOptionPane.showMessageDialog(this, "Habitación creada exitosamente.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en los datos numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnEliminarHab.addActionListener(e -> {
            String num = JOptionPane.showInputDialog("Ingrese número de habitación a eliminar:");
            Habitacion h = sistema.buscarHabitacionPorNumero(num);
            if (h != null) {
                sistema.eliminarHabitacion(h);
                actualizarTablaHabitaciones();
                JOptionPane.showMessageDialog(this, "Eliminada.");
            } else {
                JOptionPane.showMessageDialog(this, "No encontrada.");
            }
        });

        // --- Eventos Reservas ---
        btnCrearRes.addActionListener(e -> {
            String doc = JOptionPane.showInputDialog("Documento del Huésped:");
            Huesped h = sistema.buscarHuespedPorDocumento(doc);
            if(h == null) {
                JOptionPane.showMessageDialog(this, "Huésped no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String num = JOptionPane.showInputDialog("Número de Habitación:");
            Habitacion hab = sistema.buscarHabitacionPorNumero(num);
            if(hab == null || !hab.isEstaDisponible()) {
                JOptionPane.showMessageDialog(this, "Habitación no existe o no está disponible.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String ingreso = JOptionPane.showInputDialog("Fecha Ingreso (DD/MM/AAAA):");
            String salida = JOptionPane.showInputDialog("Fecha Salida (DD/MM/AAAA):");
            String idRes = "RES-" + System.currentTimeMillis();
            
            hab.setEstaDisponible(false); // Cambia estado
            double costoTotal = hab.calcularCosto(); // Polimorfismo
            
            Reserva res = new Reserva(idRes, h, hab, ingreso, salida, costoTotal);
            sistema.agregarReserva(res);
            
            actualizarTablaReservas();
            actualizarTablaHabitaciones();
            
            // Generar comprobante
            String comprobante = "--- COMPROBANTE ---\n" +
                                 "ID: " + idRes + "\n" +
                                 "Huésped: " + h.getNombreCompleto() + "\n" +
                                 "Habitación: " + hab.getNumeroHabitacion() + "\n" +
                                 "Total: $" + costoTotal;
            JOptionPane.showMessageDialog(this, comprobante, "Reserva Creada", JOptionPane.INFORMATION_MESSAGE);
        });

        btnCancelarRes.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("ID de Reserva:");
            Reserva r = sistema.buscarReservaPorId(id);
            if (r != null) {
                r.getCuarto().setEstaDisponible(true); // Liberar cuarto
                sistema.cancelarReserva(r);
                actualizarTablaReservas();
                actualizarTablaHabitaciones();
                JOptionPane.showMessageDialog(this, "Reserva Cancelada.");
            } else {
                JOptionPane.showMessageDialog(this, "No encontrada.");
            }
        });
    }

    private void actualizarTablaHabitaciones() {
        modeloHabitaciones.setRowCount(0);
        for (Habitacion h : sistema.getListaHabitaciones()) {
            String tipo = h instanceof Suite ? "Suite" : (h instanceof HabitacionDoble ? "Doble" : "Simple");
            modeloHabitaciones.addRow(new Object[]{
                h.getNumeroHabitacion(), tipo, h.calcularCosto(), h.isEstaDisponible() ? "Sí" : "No"
            });
        }
    }

    private void actualizarTablaReservas() {
        modeloReservas.setRowCount(0);
        for (Reserva r : sistema.getListaReservas()) {
            modeloReservas.addRow(new Object[]{
                r.getIdReserva(), r.getCliente().getNombreCompleto(), r.getCuarto().getNumeroHabitacion(),
                r.getFechaIngreso(), r.getFechaSalida(), r.getCostoTotal()
            });
        }
    }

    private void actualizarTablaHuespedes() {
        modeloHuespedes.setRowCount(0);
        for (Huesped h : sistema.getListaHuespedes()) {
            modeloHuespedes.addRow(new Object[]{
                h.getDocumentoIdentidad(), h.getNombreCompleto(), h.getNacionalidad(), h.getTelefono()
            });
        }
    }

    private boolean ValidarCamposHuesped() {
        if (lblNombre.getText().isEmpty() || jblApellido.getText().isEmpty() ||
            lblDocumento.getText().isEmpty() || jTextField1.getText().isEmpty()) { // jTextField1 es Nacionalidad
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void CrearHuesped() {
        if (ValidarCamposHuesped()) {
            try {
                String doc = lblDocumento.getText();
                if(sistema.buscarHuespedPorDocumento(doc) != null) {
                    JOptionPane.showMessageDialog(this, "El huésped ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String nombreCompleto = lblNombre.getText() + " " + jblApellido.getText();
                String telefono = lblTelefono.getText();
                String correo = lblCorreo.getText();
                String nacionalidad = jTextField1.getText(); // El campo al lado de nacionalidad es jTextField1
                
                // Creación
                Huesped nuevo = new Huesped(nacionalidad, "Efectivo", doc, nombreCompleto, telefono, correo);
                sistema.agregarHuesped(nuevo);
                actualizarTablaHuespedes();
                JOptionPane.showMessageDialog(this, "Huésped registrado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
                // Limpiar campos
                lblNombre.setText(""); jblApellido.setText(""); lblDocumento.setText("");
                lblTelefono.setText(""); lblCorreo.setText(""); jTextField1.setText(""); lblEdad.setText("");
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al procesar los datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
