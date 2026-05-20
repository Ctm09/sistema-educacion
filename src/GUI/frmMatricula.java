package GUI;

import ArreglosListas.ArrayAlumno;
import ArreglosListas.matrizMatricula;
import ArreglosListas.vectorCurso;
import Clases.Alumno;
import Clases.Curso;
import Clases.RegistroAcciones;
import Clases.ServicioPrioridad;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.util.PriorityQueue;

public class frmMatricula extends javax.swing.JInternalFrame {


    DefaultTableModel modelo;
    ArrayAlumno arrayAlumnos;
    vectorCurso vectorCursos;
    matrizMatricula matriz;
    frmRegistroAcciones registroFrame;

    public frmMatricula(frmRegistroAcciones registroFrame) {
        initComponents();
        arrayAlumnos = new ArrayAlumno();
        cargarAlumnoComboBox();
        vectorCursos = new vectorCurso();
        matriz = new matrizMatricula();
        cargarCursoComboBox();
        modelo = (DefaultTableModel) tblMatriculas.getModel();
        modelo.setRowCount(0);  // Clear the table
        cargarMatriculasDesdeArchivo();
        this.registroFrame = registroFrame; // Guarda la referencia de FrameRegistroAcciones
    }

    private void cargarMatriculasDesdeArchivo() {
        List<String[]> matriculas = matrizMatricula.cargarMatriculas();
        for (String[] matricula : matriculas) {
            modelo.addRow(matricula);
        }
    }

    private void limpiarCampos() {
        txtCodigoMatricula.setText("");
        cmbAlumno.setSelectedIndex(0);
        txtAlumno.setText("");
        txtDni.setText("");
        cmbCurso.setSelectedIndex(0);
        txtCurso.setText("");
        tblMatriculas.clearSelection();
        txtCodigoMatricula.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnAgregar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnEliminar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblMatriculas = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        txtCodigoMatricula = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        cmbAlumno = new javax.swing.JComboBox<>();
        cmbCurso = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtAlumno = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtCurso = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        btnBuscarAlumno = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();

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
        jScrollPane1.setViewportView(jTable1);

        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registro Matriculas");

        btnAgregar.setText("AGREGAR");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setText("REGISTRO DE MATRICULAS");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
        );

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

        tblMatriculas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "CD. MATRICULA", "CD. ALUMNO", "ALUMNO", "DNI ", "CD. CURSO", "CURSO"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblMatriculas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMatriculasMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblMatriculas);

        jLabel10.setText("Codigo de Matricula :");

        jLabel14.setText("Codigo del Alumno:");

        cmbAlumno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Selccionar --" }));
        cmbAlumno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbAlumnoActionPerformed(evt);
            }
        });

        cmbCurso.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Selccionar --" }));
        cmbCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbCursoActionPerformed(evt);
            }
        });

        jLabel15.setText("Codigo del Curso:");

        jLabel2.setText("Nombre alumno: ");

        jLabel3.setText("Nombre Curso:");

        jLabel4.setText("DNI:");

        btnBuscarAlumno.setText("BuscarAlumno");
        btnBuscarAlumno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarAlumnoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addGap(29, 29, 29)
                        .addComponent(txtCodigoMatricula))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel14)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbAlumno, 0, 275, Short.MAX_VALUE)
                            .addComponent(txtAlumno)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel15)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbCurso, 0, 275, Short.MAX_VALUE)
                            .addComponent(txtCurso)
                            .addComponent(txtDni))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBuscarAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtCodigoMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(cmbAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscarAlumno))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(cmbCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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
                        .addContainerGap()
                        .addComponent(jScrollPane2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar)
                    .addComponent(btnEliminar)
                    .addComponent(btnActualizar))
                .addGap(35, 35, 35)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String codigoAlumno = (String) cmbAlumno.getSelectedItem();
        String alumno = txtAlumno.getText();
        String curso = txtCurso.getText();

        int filaSeleccionada = tblMatriculas.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione una matrícula para eliminar",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar esta matrícula?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            String codigoMatricula = modelo.getValueAt(filaSeleccionada, 0).toString();
            modelo.removeRow(filaSeleccionada);
            matrizMatricula.eliminarMatricula(codigoMatricula);

            // Registrar la acción
            String accion = String.format("Matricula eliminada - Alumno: %s (%s) - Curso: %s - Fecha: %s",
                    alumno,
                    codigoAlumno,
                    curso,
                    new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date())
            );

            // Registrar en el singleton
            RegistroAcciones.getInstancia().registrarAccion(accion);

            // Actualizar el frame de registro si existe
            if (registroFrame != null) {
                registroFrame.actualizarRegistro();
            }

            actualizarArchivo();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Matrícula eliminada correctamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void cmbCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCursoActionPerformed
        String codigoCurso = (String) cmbCurso.getSelectedItem();
        if (codigoCurso != null) { // Verificar si el valor seleccionado no es nulo
            Curso curso = vectorCursos.obtenerCursoPorCodigo(codigoCurso);

            if (curso != null) {
                txtCurso.setText(curso.getAsignatura());
            } else {
                txtCurso.setText("Curso no encontrado");
            }
        }
    }//GEN-LAST:event_cmbCursoActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        String codigoMatricula = txtCodigoMatricula.getText();
        String codigoAlumno = (String) cmbAlumno.getSelectedItem();
        String alumno = txtAlumno.getText();
        String dni = txtDni.getText();
        String codigoCurso = (String) cmbCurso.getSelectedItem();
        String curso = txtCurso.getText();

        if (!validarMatricula()) {
            return;
        }

        if (codigoMatricula.isEmpty() || alumno.isEmpty() || dni.isEmpty() || curso.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben estar llenos", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Crear array con los datos de la nueva matrícula
        String[] nuevaMatricula = {
            codigoMatricula,
            codigoAlumno,
            alumno,
            dni,
            codigoCurso,
            curso
        };

        // Añadir la fila a la tabla
        modelo.addRow(nuevaMatricula);
        // Registrar la acción
        String accion = String.format("Nueva matrícula - Alumno: %s (%s) - Curso: %s - Fecha: %s",
                alumno,
                codigoAlumno,
                curso,
                new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date())
        );

        // Registrar en el singleton
        RegistroAcciones.getInstancia().registrarAccion(accion);

        // Actualizar el frame de registro si existe
        if (registroFrame != null) {
            registroFrame.actualizarRegistro();
        }
        // Crear lista temporal con solo la nueva matrícula
        List<String[]> matriculas = new ArrayList<>();
        matriculas.add(nuevaMatricula);

        // Guardar la nueva matrícula en el archivo
        matrizMatricula.guardarMatriculas(matriculas);

        // Limpiar campos
        limpiarCampos();

        // Confirmación
        JOptionPane.showMessageDialog(this, "Matrícula agregada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String codigoMatricula = txtCodigoMatricula.getText().trim();

        if (codigoMatricula.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un código de matrícula",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean encontrado = false;
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (modelo.getValueAt(i, 0).toString().equals(codigoMatricula)) {
                // Seleccionar la fila encontrada
                tblMatriculas.setRowSelectionInterval(i, i);
                // Mostrar los datos en los campos
                cmbAlumno.setSelectedItem(modelo.getValueAt(i, 1).toString());
                txtAlumno.setText(modelo.getValueAt(i, 2).toString());
                txtDni.setText(modelo.getValueAt(i, 3).toString());
                cmbCurso.setSelectedItem(modelo.getValueAt(i, 4).toString());
                txtCurso.setText(modelo.getValueAt(i, 5).toString());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "Matrícula no encontrada",
                    "Error", JOptionPane.ERROR_MESSAGE);
            limpiarCampos();
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        int filaSeleccionada = tblMatriculas.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione una matrícula para actualizar",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String codigoMatricula = txtCodigoMatricula.getText();
        String codigoAlumno = (String) cmbAlumno.getSelectedItem();
        String alumno = txtAlumno.getText();
        String dni = txtDni.getText();
        String codigoCurso = (String) cmbCurso.getSelectedItem();
        String curso = txtCurso.getText();

        if (codigoMatricula.isEmpty() || alumno.isEmpty() || dni.isEmpty() || curso.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben estar llenos",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Actualizar la tabla
        modelo.setValueAt(codigoMatricula, filaSeleccionada, 0);
        modelo.setValueAt(codigoAlumno, filaSeleccionada, 1);
        modelo.setValueAt(alumno, filaSeleccionada, 2);
        modelo.setValueAt(dni, filaSeleccionada, 3);
        modelo.setValueAt(codigoCurso, filaSeleccionada, 4);
        modelo.setValueAt(curso, filaSeleccionada, 5);

        // Actualizar el archivo
        actualizarArchivo();

        // Registrar la acción
        String accion = String.format("Matricula actualizada - Alumno: %s (%s) - Curso: %s - Fecha: %s",
                alumno,
                codigoAlumno,
                curso,
                new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date())
        );

        // Registrar en el singleton
        RegistroAcciones.getInstancia().registrarAccion(accion);

        // Actualizar el frame de registro si existe
        if (registroFrame != null) {
            registroFrame.actualizarRegistro();
        }

        JOptionPane.showMessageDialog(this, "Matrícula actualizada correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        limpiarCampos();

    }//GEN-LAST:event_btnActualizarActionPerformed

    private void cmbAlumnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbAlumnoActionPerformed
        String codigoAlumno = (String) cmbAlumno.getSelectedItem();
        Alumno alumno = arrayAlumnos.obtenerAlumnoPorCodigo(codigoAlumno);

        if (alumno != null) {
            txtAlumno.setText(alumno.getNombre());
            txtDni.setText(alumno.getDni());
        }
    }//GEN-LAST:event_cmbAlumnoActionPerformed

    private void tblMatriculasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMatriculasMouseClicked
        int filaSeleccionada = tblMatriculas.getSelectedRow();
        if (filaSeleccionada >= 0) {
            // Obtener datos de la fila seleccionada
            String codigoMatricula = modelo.getValueAt(filaSeleccionada, 0).toString();
            String codigoAlumno = modelo.getValueAt(filaSeleccionada, 1).toString();
            String alumno = modelo.getValueAt(filaSeleccionada, 2).toString();
            String dni = modelo.getValueAt(filaSeleccionada, 3).toString();
            String codigoCurso = modelo.getValueAt(filaSeleccionada, 4).toString();
            String curso = modelo.getValueAt(filaSeleccionada, 5).toString();

            // Establecer los valores en los campos
            txtCodigoMatricula.setText(codigoMatricula);
            cmbAlumno.setSelectedItem(codigoAlumno);
            txtAlumno.setText(alumno);
            txtDni.setText(dni);
            cmbCurso.setSelectedItem(codigoCurso);
            txtCurso.setText(curso);
        }
    }//GEN-LAST:event_tblMatriculasMouseClicked

    private void btnBuscarAlumnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarAlumnoActionPerformed
        // Buscar por código
        String dni = txtDni.getText().trim();
        Alumno alumno = arrayAlumnos.buscarAlumno(dni);

        if (alumno != null) {
            // Llenar los campos con la información del ArrayAlumno
            txtAlumno.setText(alumno.getNombre());
            txtDni.setText(alumno.getDni());
            cmbAlumno.setSelectedItem(alumno.getCodigoAlumno());
        } else {
            JOptionPane.showMessageDialog(this, "Alumno no encontrado");
            limpiarCampos();
        }
    }//GEN-LAST:event_btnBuscarAlumnoActionPerformed

    private void cargarAlumnoComboBox() {
        // Llenar el JComboBox con los códigos de alumnos
        for (String codigo : arrayAlumnos.obtenerCodigosAlumnos()) {
            cmbAlumno.addItem(codigo);
        }
    }

    private void cargarCursoComboBox() {
        // Llenar el JComboBox con los códigos de cursos
        for (String codigo : vectorCursos.obtenerCodigosCursos()) {
            cmbCurso.addItem(codigo);
        }
    }

    // Método auxiliar para actualizar el archivo
    private void actualizarArchivo() {
        List<String[]> matriculas = new ArrayList<>();

        // Obtener todas las filas de la tabla
        for (int i = 0; i < modelo.getRowCount(); i++) {
            String[] matricula = new String[6];
            for (int j = 0; j < modelo.getColumnCount(); j++) {
                matricula[j] = modelo.getValueAt(i, j).toString();
            }
            matriculas.add(matricula);
        }

        // Sobrescribir el archivo con los datos actualizados
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("matriculas.A", false))) {
            for (String[] matricula : matriculas) {
                String linea = String.join(",", matricula);
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al actualizar el archivo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private boolean validarMatricula() {
        // Evitar duplicados
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (modelo.getValueAt(i, 1).equals(txtAlumno)
                    && modelo.getValueAt(i, 4).equals(txtCurso)) {
                JOptionPane.showMessageDialog(this,
                        "El alumno ya está matriculado en este curso",
                        "Matrícula Duplicada",
                        JOptionPane.WARNING_MESSAGE);
                return false;
            }
        }

        // Validaciones adicionales
        if (txtAlumno == null || txtCurso == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un alumno y un curso",
                    "Datos Incompletos",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnBuscarAlumno;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JComboBox<String> cmbAlumno;
    private javax.swing.JComboBox<String> cmbCurso;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblMatriculas;
    private javax.swing.JTextField txtAlumno;
    private javax.swing.JTextField txtCodigoMatricula;
    private javax.swing.JTextField txtCurso;
    private javax.swing.JTextField txtDni;
    // End of variables declaration//GEN-END:variables
}
