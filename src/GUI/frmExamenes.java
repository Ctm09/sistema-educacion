package GUI;

import ArreglosListas.*;
import Clases.Curso;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class frmExamenes extends javax.swing.JInternalFrame {

    private ListaCircularExamenes listaExamenes;
    private DefaultTableModel modeloTabla;
    private ArrayList<Curso> cursos;

    public frmExamenes(ArrayList<Curso> cursos) {
        this.cursos = cursos;
        listaExamenes = new ListaCircularExamenes();
        initComponents();
        modeloTabla = (DefaultTableModel) tblExamenes.getModel();
        llenarComboBoxCursos();
        limpiarCampos();
        cargarTabla();
        tblExamenes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblExamenesMouseClicked(evt);
            }
        });
    }

    private void tblExamenesMouseClicked(java.awt.event.MouseEvent evt) {
        // Obtener la fila seleccionada
        int filaSeleccionada = tblExamenes.getSelectedRow();
        if (filaSeleccionada != -1) {
            // Obtener los valores de la fila seleccionada
            String tipoExamen = (String) modeloTabla.getValueAt(filaSeleccionada, 0);
            String curso = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
            String semana = (String) modeloTabla.getValueAt(filaSeleccionada, 2);

            // Asignar los valores a los campos
            txtTipo.setText(tipoExamen);
            txtSemana.setText(semana);

            // Seleccionar el curso en el ComboBox
            for (int i = 0; i < cmbCurso.getItemCount(); i++) {
                if (cmbCurso.getItemAt(i).equalsIgnoreCase(curso)) {
                    cmbCurso.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void llenarComboBoxCursos() {
        for (Curso curso : cursos) {
            cmbCurso.addItem(curso.getAsignatura());
        }
    }

    private void limpiarCampos() {
        txtTipo.setText("");
        txtSemana.setText("");
        cmbCurso.setSelectedIndex(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        cmbCurso = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtTipo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtSemana = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblExamenes = new javax.swing.JTable();
        btnActualizar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnContar = new javax.swing.JButton();
        btnExamenActual = new javax.swing.JButton();
        btnRotarExamen = new javax.swing.JButton();

        setClosable(true);
        setTitle("REGISTRO EXAMENES");

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setText("REGISTRO DE EXAMENES");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(109, 109, 109))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1))
        );

        jLabel15.setText("Codigo del Curso:");

        cmbCurso.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Selccionar --" }));
        cmbCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbCursoActionPerformed(evt);
            }
        });

        jLabel2.setText("Tipo de examen: ");

        jLabel4.setText("Semana: ");

        txtSemana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSemanaActionPerformed(evt);
            }
        });

        tblExamenes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "TIPO DE EXAMEN", "CURSO", "SEMANA"
            }
        ));
        jScrollPane1.setViewportView(tblExamenes);

        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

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

        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnContar.setText("CONTAR");
        btnContar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnContarActionPerformed(evt);
            }
        });

        btnExamenActual.setText("EXAMEN ACTUAL");
        btnExamenActual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExamenActualActionPerformed(evt);
            }
        });

        btnRotarExamen.setText("ROTAR EXAMEN");
        btnRotarExamen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRotarExamenActionPerformed(evt);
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
                        .addGap(47, 47, 47)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 471, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel15)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel2)
                                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(40, 40, 40)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmbCurso, 0, 315, Short.MAX_VALUE)
                                    .addComponent(txtTipo)
                                    .addComponent(txtSemana)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(146, 146, 146)
                                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37)
                                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addComponent(btnContar)
                        .addGap(46, 46, 46)
                        .addComponent(btnExamenActual)
                        .addGap(54, 54, 54)
                        .addComponent(btnRotarExamen)))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel15)
                    .addComponent(cmbCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtSemana, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizar)
                    .addComponent(btnEliminar)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnContar)
                    .addComponent(btnExamenActual)
                    .addComponent(btnRotarExamen))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCursoActionPerformed

    }//GEN-LAST:event_cmbCursoActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // Obtener la fila seleccionada
        int filaSeleccionada = tblExamenes.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un examen para actualizar.");
            return;
        }

        // Obtener los valores nuevos desde los campos de entrada
        String nuevoTipoExamen = txtTipo.getText();
        String nuevoCurso = (String) cmbCurso.getSelectedItem();
        String nuevaSemana = txtSemana.getText();

        // Validación de campos vacíos
        if (nuevoTipoExamen.isEmpty() || nuevoCurso == null || nuevaSemana.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.");
            return;
        }

        // Actualizar el examen en la lista circular
        NodoExamen actual = listaExamenes.getNodoEnPosicion(filaSeleccionada);
        if (actual != null) {
            actual.setTipoExamen(nuevoTipoExamen);
            actual.setCurso(nuevoCurso);
            actual.setSemana(nuevaSemana);

            JOptionPane.showMessageDialog(this, "Examen actualizado exitosamente.");
        } else {
            JOptionPane.showMessageDialog(this, "Hubo un error al actualizar el examen.");
        }

        cargarTabla();
        limpiarCampos();

    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        String tipoExamen = txtTipo.getText();
        String curso = (String) cmbCurso.getSelectedItem();
        String semana = txtSemana.getText();

        // Validación de campos vacíos
        if (tipoExamen.isEmpty() || curso == null || semana.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.");
            return;
        }
        for (String[] examen : listaExamenes.mostrarExamenes()) {
            if (examen[0].equalsIgnoreCase(tipoExamen) && examen[1].equalsIgnoreCase(curso) && examen[2].equalsIgnoreCase(semana)) {
                JOptionPane.showMessageDialog(this, "Ya existe un examen con este tipo, curso y semana.");
                limpiarCampos();
                return; // Salimos del método sin agregar el examen

            }
        }
        // Agregar el examen a la lista circular
        boolean exito = listaExamenes.agregarExamen(tipoExamen, curso, semana);
        if (exito) {
            JOptionPane.showMessageDialog(this, "Examen agregado exitosamente.");
            cargarTabla();  // Actualizar la tabla con los exámenes
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Hubo un error al agregar el examen.");
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // Obtener la fila seleccionada
        int filaSeleccionada = tblExamenes.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un examen para eliminar.");
            return;
        }

        // Obtener los valores de la fila seleccionada
        String tipoExamen = (String) modeloTabla.getValueAt(filaSeleccionada, 0);
        String curso = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
        String semana = (String) modeloTabla.getValueAt(filaSeleccionada, 2);

        // Buscar y eliminar el examen de la lista circular
        for (int i = 0; i < listaExamenes.mostrarExamenes().size(); i++) {
            String[] examen = listaExamenes.mostrarExamenes().get(i);
            if (examen[0].equalsIgnoreCase(tipoExamen) && examen[1].equalsIgnoreCase(curso) && examen[2].equalsIgnoreCase(semana)) {
                listaExamenes.eliminarExamen(i);
                JOptionPane.showMessageDialog(this, "Examen eliminado.");
                cargarTabla();
                limpiarCampos();
                return;
            }
        }

    }//GEN-LAST:event_btnEliminarActionPerformed
    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (String[] examen : listaExamenes.mostrarExamenes()) {
            modeloTabla.addRow(examen);
        }
    }
    private void txtSemanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSemanaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSemanaActionPerformed

    private void btnContarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContarActionPerformed
        int totalExamenes = listaExamenes.contarExamenes();
        JOptionPane.showMessageDialog(this,
                "Total de Exámenes: " + totalExamenes
        );
    }//GEN-LAST:event_btnContarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // Obtener el curso seleccionado
        String cursoSeleccionado = (String) cmbCurso.getSelectedItem();

        // Validar que se haya seleccionado un curso
        if (cursoSeleccionado == null || cursoSeleccionado.equals("-- Selccionar --")) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un curso.");
            return;
        }

        // Buscar exámenes del curso
        ArrayList<String[]> examenesDelCurso = listaExamenes.buscarExamenesPorCurso(cursoSeleccionado);

        // Limpiar la tabla
        modeloTabla.setRowCount(0);

        // Mostrar los exámenes encontrados
        if (!examenesDelCurso.isEmpty()) {
            for (String[] examen : examenesDelCurso) {
                modeloTabla.addRow(examen);
            }
            JOptionPane.showMessageDialog(this,
                    "Se encontraron " + examenesDelCurso.size()
                    + " exámenes para el curso " + cursoSeleccionado
            );
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se encontraron exámenes para el curso " + cursoSeleccionado
            );
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnExamenActualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExamenActualActionPerformed
        NodoExamen examenActual = listaExamenes.getNodoEnPosicion(0);
        if (examenActual != null) {
            JOptionPane.showMessageDialog(this,
                    "Examen Actual:\n"
                    + "Tipo: " + examenActual.getTipoExamen() + "\n"
                    + "Curso: " + examenActual.getCurso() + "\n"
                    + "Semana: " + examenActual.getSemana()
            );
        } else {
            JOptionPane.showMessageDialog(this, "No hay exámenes en la lista.");
        }
    }//GEN-LAST:event_btnExamenActualActionPerformed

    private void btnRotarExamenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRotarExamenActionPerformed
        NodoExamen examenRotado = listaExamenes.asignarSiguienteExamen();
        if (examenRotado != null) {
            JOptionPane.showMessageDialog(this,
                    "Examen Rotado:\n"
                    + "Tipo: " + examenRotado.getTipoExamen() + "\n"
                    + "Curso: " + examenRotado.getCurso() + "\n"
                    + "Semana: " + examenRotado.getSemana()
            );
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "No hay exámenes para rotar.");
        }
    }//GEN-LAST:event_btnRotarExamenActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnContar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnExamenActual;
    private javax.swing.JButton btnRotarExamen;
    private javax.swing.JComboBox<String> cmbCurso;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblExamenes;
    private javax.swing.JTextField txtSemana;
    private javax.swing.JTextField txtTipo;
    // End of variables declaration//GEN-END:variables

}
