package GUI;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import ArreglosListas.vectorCurso;
import Clases.Curso;

public class frmCurso extends javax.swing.JInternalFrame {

    vectorCurso vectorCurso = new vectorCurso();
    ;
    DefaultTableModel modelo;

    public frmCurso() {
        initComponents();
        modelo = (DefaultTableModel) tblCursos.getModel();
        vectorCurso.cargarCursosDesdeArchivo();
        actualizarTabla();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton5 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtAsignatura = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtCiclo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtCreditos = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtHoras = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblCursos = new javax.swing.JTable();
        btnActualizar = new javax.swing.JButton();

        jButton5.setText("jButton5");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registro Cursos");

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setText("REGISTRO DE CURSOS");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(116, 116, 116))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        jLabel2.setText("Asigntura");

        jLabel3.setText("Ciclo");

        jLabel4.setText("Creditos");

        jLabel7.setText("Horas");

        btnAgregar.setText("AGREGAR");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        jLabel5.setText("Codigo");

        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        tblCursos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "CODIGO", "ASIGNATURA", "CICLO", "HORAS", "CREDITOS"
            }
        ));
        tblCursos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCursosMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblCursos);

        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(12, 12, 12)
                                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(54, 54, 54)
                                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel7))
                                    .addGap(19, 19, 19)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtHoras, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(txtCiclo, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(26, 26, 26)
                                            .addComponent(jLabel4)
                                            .addGap(18, 18, 18)
                                            .addComponent(txtCreditos, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(6, 6, 6)
                                .addComponent(txtAsignatura, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(50, 50, 50)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 18, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane3)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(jLabel5))
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(btnAgregar)))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(jLabel3)
                        .addGap(20, 20, 20)
                        .addComponent(jLabel7))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCiclo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addComponent(jLabel4))
                            .addComponent(txtCreditos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addComponent(txtHoras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnActualizar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBuscar)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtAsignatura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEliminar))))
                .addGap(34, 34, 34)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void actualizarTabla() {
        modelo.setRowCount(0);
        for (Curso curso : vectorCurso.listarCursos()) {
            modelo.addRow(new Object[]{
                curso.getCodCurso(),
                curso.getAsignatura(),
                curso.getCiclo(),
                curso.getCreditos(),
                curso.getHoras()
            });
        }
    }

    private void limpiar() {
        txtCodigo.setText("");
        txtAsignatura.setText("");
        txtCiclo.setText("");
        txtCreditos.setText("");
        txtHoras.setText("");
    }

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {
            // Obtener los datos del formulario
            String asignatura = txtAsignatura.getText();
            String codigo = txtCodigo.getText();

            // Verificar que todos los campos estén llenos
            if (asignatura.isEmpty() || txtCiclo.getText().isEmpty() || txtHoras.getText().isEmpty() || txtCreditos.getText().isEmpty() || codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos deben estar completados.");
                return;
            }

            int ciclo = Integer.parseInt(txtCiclo.getText());
            int horas = Integer.parseInt(txtHoras.getText());
            int creditos = Integer.parseInt(txtCreditos.getText());

            // Verificar si el curso ya existe
            Curso cursoExistente = vectorCurso.buscarCurso(codigo);

            if (cursoExistente != null) {
                JOptionPane.showMessageDialog(this, "El curso con código " + codigo + " ya existe. Use el botón de actualizar.");
            } else {
                // Si el curso no existe, agregar uno nuevo
                boolean agregado = vectorCurso.agregarCurso(codigo, ciclo, creditos, horas, asignatura);
                if (agregado) {
                    JOptionPane.showMessageDialog(this, "Curso agregado con éxito.");

                    // Guardar los cursos en el archivo después de agregar
                    vectorCurso.guardarCursosEnArchivo();

                    // Actualizar la tabla y limpiar los campos
                    limpiar();            
                    actualizarTabla();    
                } else {
                    JOptionPane.showMessageDialog(this, "No se puede agregar, límite alcanzado.");
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese valores numéricos válidos para ciclo, créditos y horas.");
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int filaSeleccionada = tblCursos.getSelectedRow();
        if (filaSeleccionada >= 0) {
            String cdCurso = tblCursos.getValueAt(filaSeleccionada, 0).toString(); 
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar el curso seleccionado?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                if (vectorCurso.eliminarCurso(cdCurso)) {
                    // Guardar los cambios en el archivo después de eliminar el curso
                    vectorCurso.guardarCursosEnArchivo();
                    limpiar();  
                    actualizarTabla();  
                    txtCodigo.setEditable(true);
                    JOptionPane.showMessageDialog(this, "Curso eliminado con éxito");
                } else if (confirmacion == JOptionPane.NO_OPTION) {
                    limpiar();
                    txtCodigo.setEditable(true);
                } else {

                    JOptionPane.showMessageDialog(this, "Error al eliminar el curso");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un curso para eliminar.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void tblCursosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCursosMouseClicked
        int filaSeleccionada = tblCursos.getSelectedRow(); 
        if (filaSeleccionada >= 0) {

            String cdCurso = (String) tblCursos.getValueAt(filaSeleccionada, 0);
            String asignatura = (String) tblCursos.getValueAt(filaSeleccionada, 1);
            int ciclo = (int) tblCursos.getValueAt(filaSeleccionada, 2);
            int creditos = (int) tblCursos.getValueAt(filaSeleccionada, 3);
            int horas = (int) tblCursos.getValueAt(filaSeleccionada, 4);

            txtCodigo.setText(cdCurso);
            txtAsignatura.setText(asignatura);
            txtCiclo.setText(String.valueOf(ciclo));
            txtCreditos.setText(String.valueOf(creditos));
            txtHoras.setText(String.valueOf(horas));
            txtCodigo.setEditable(false);
        }
    }//GEN-LAST:event_tblCursosMouseClicked

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String codigoBuscar = JOptionPane.showInputDialog("Ingrese código del curso a buscar");

        // Verifica si el campo de búsqueda está vacío
        if (codigoBuscar == null || codigoBuscar.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No ha ingresado ningún código.");
            return; 
        }

        // Busca el curso en el vector
        Curso curso = vectorCurso.buscarCurso(codigoBuscar);

        // Muestra el resultado de la búsqueda
        if (curso != null) {
            JOptionPane.showMessageDialog(this,
                    "CURSO ENCONTRADO \nCódigo: " + curso.getCodCurso()
                    + "\nAsignatura: " + curso.getAsignatura()
                    + "\nCiclo: " + curso.getCiclo()
                    + "\nCréditos: " + curso.getCreditos()
                    + "\nHoras: " + curso.getHoras());
        } else {
            // Si el curso no se encuentra, mostrar un mensaje
            JOptionPane.showMessageDialog(this, "Curso no encontrado.");
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        try {
            // Obtener los datos del formulario
            String asignatura = txtAsignatura.getText();
            String codigo = txtCodigo.getText();

            // Verificar que todos los campos estén llenos
            if (asignatura.isEmpty() || txtCiclo.getText().isEmpty() || txtHoras.getText().isEmpty() || txtCreditos.getText().isEmpty() || codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos deben estar completados.");
                return;
            }

            int ciclo = Integer.parseInt(txtCiclo.getText());
            int horas = Integer.parseInt(txtHoras.getText());
            int creditos = Integer.parseInt(txtCreditos.getText());

            // Buscar si el curso existe
            Curso cursoExistente = vectorCurso.buscarCurso(codigo);

            if (cursoExistente != null) {
                // Si el curso existe, modificar sus datos
                boolean modificado = vectorCurso.modificarCurso(codigo, ciclo, creditos, horas, asignatura);
                if (modificado) {
                    JOptionPane.showMessageDialog(this, "Curso actualizado con éxito.");

                    // Guardar los cursos en el archivo después de actualizar
                    vectorCurso.guardarCursosEnArchivo();

                    // Actualizar la tabla y limpiar los campos
                    limpiar();            
                    actualizarTabla();    
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo actualizar el curso.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "El curso con código " + codigo + " no existe. Use el botón de agregar.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese valores numéricos válidos para ciclo, créditos y horas.");
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblCursos;
    private javax.swing.JTextField txtAsignatura;
    private javax.swing.JTextField txtCiclo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtCreditos;
    private javax.swing.JTextField txtHoras;
    // End of variables declaration//GEN-END:variables
}
