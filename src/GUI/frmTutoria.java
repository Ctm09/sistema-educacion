package GUI;

import ArreglosListas.ListaEnlazadaDocente;
import ArreglosListas.vectorCurso;
import Clases.Curso;
import Clases.Docente;
import Clases.Tutoria;
import ArreglosListas.ArbolTutorias;
import ArreglosListas.NodoTutoria;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmTutoria extends javax.swing.JInternalFrame {

    private ArbolTutorias arbolTutorias;
    private vectorCurso vectorCursos;
    private ListaEnlazadaDocente listaDocente;

    public frmTutoria() {
        initComponents();
        arbolTutorias = new ArbolTutorias();
        vectorCursos = new vectorCurso();
        listaDocente = new ListaEnlazadaDocente();
        listaDocente.cargarDocentesDesdeArchivo();
        cargarCursoComboBox();
        cargarDocentesComboBox();
        cargarTablaTutorias();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTutorias = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        txtHoraInicio = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtDocente = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        cboCurso = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnBuscarDocenteporCodigo = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        cboEstado = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();
        txtCurso = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();
        cboDocente = new javax.swing.JComboBox<>();
        jLabel20 = new javax.swing.JLabel();
        txtCapacidad = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtHoraFin = new javax.swing.JTextField();
        btnConsultar = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        btnActualizarTabla = new javax.swing.JButton();

        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setText("REGISTRO DE TUTORES");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(271, 271, 271))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        tblTutorias.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "COD. TUTOR", "COD. DOCENTE", "TUTOR", "COD.CURSO", "CURSO", "HORA INICIO", "HORA FIN", "CAPACIDAD", "ESTADO"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, true, true, true, true, true, false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTutorias.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTutoriasMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblTutorias);
        if (tblTutorias.getColumnModel().getColumnCount() > 0) {
            tblTutorias.getColumnModel().getColumn(0).setResizable(false);
            tblTutorias.getColumnModel().getColumn(5).setResizable(false);
            tblTutorias.getColumnModel().getColumn(6).setResizable(false);
        }

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Tutor"));

        jLabel14.setText("Codigo:");

        jLabel15.setText("Curso:");

        cboCurso.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Seleccionar --" }));
        cboCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboCursoActionPerformed(evt);
            }
        });

        btnRegistrar.setText("REGISTRAR");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnBuscarDocenteporCodigo.setText("BUSCAR");
        btnBuscarDocenteporCodigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarDocenteporCodigoActionPerformed(evt);
            }
        });

        jLabel18.setText("Estado:");

        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "--Seleccionar--", "Activo", "Inactivo" }));

        jLabel19.setText("Hora Inicio:");

        txtCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCursoActionPerformed(evt);
            }
        });

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        cboDocente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Seleccionar --" }));
        cboDocente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboDocenteActionPerformed(evt);
            }
        });

        jLabel20.setText("Capacidad Max:");

        jLabel21.setText("Hora Fin:");

        btnConsultar.setText("CONSULTAR");
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });

        jLabel16.setText("Tutor:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel19)
                                .addGap(18, 18, 18)
                                .addComponent(txtHoraInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel21)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtHoraFin, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 93, Short.MAX_VALUE)
                                .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(32, 32, 32)
                                .addComponent(btnBuscarDocenteporCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(49, 49, 49)
                                .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(39, 39, 39)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, 102, Short.MAX_VALUE)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(19, 19, 19))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(97, 97, 97))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cboCurso, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(12, 12, 12))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(cboDocente, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(txtCurso, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(37, 37, 37)
                                .addComponent(txtDocente, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(8, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cboDocente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16)
                            .addComponent(txtDocente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15)
                            .addComponent(cboCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19)
                            .addComponent(txtHoraInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel21)
                            .addComponent(txtHoraFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscarDocenteporCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel20)
                            .addComponent(txtCapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18)
                            .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );

        btnActualizarTabla.setText("ACTUALIZAR REGISTRO");
        btnActualizarTabla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarTablaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGap(292, 292, 292)
                .addComponent(btnActualizarTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnActualizarTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cargarCursoComboBox() {
        cboCurso.removeAllItems();
        cboCurso.addItem("-- Seleccionar --");
        for (String codigo : vectorCursos.obtenerCodigosCursos()) {
            cboCurso.addItem(codigo);
        }
    }

    private void cargarDocentesComboBox() {
        cboDocente.removeAllItems();
        cboDocente.addItem("-- Seleccionar --");
        for (String codigo : listaDocente.obtenerCodigosDocentes()) {
            cboDocente.addItem(codigo);
        }
    }

    private void cargarTablaTutorias() {
        DefaultTableModel modelo = (DefaultTableModel) tblTutorias.getModel();
        modelo.setRowCount(0);
        recorrerArbolParaTabla(arbolTutorias.getRaiz(), modelo);
    }

    private void recorrerArbolParaTabla(NodoTutoria nodo, DefaultTableModel modelo) {
        if (nodo != null) {
            recorrerArbolParaTabla(nodo.getIzquierdo(), modelo);

            Tutoria tutoria = nodo.getTutoria();
            modelo.addRow(new Object[]{
                tutoria.getCodigo(),
                tutoria.getCodigoDocente(),
                tutoria.getApellido(),
                tutoria.getCodigoCurso(),
                tutoria.getCurso(),
                tutoria.getHoraInicio(),
                tutoria.getHoraFin(),
                tutoria.getCapacidad(),
                tutoria.getEstado()
            });

            recorrerArbolParaTabla(nodo.getDerecho(), modelo);
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        cboDocente.setSelectedIndex(0);
        cboCurso.setSelectedIndex(0);
        txtDocente.setText("");
        txtCurso.setText("");
        txtHoraInicio.setText("");
        txtHoraFin.setText("");
        txtCapacidad.setText("");
        cboEstado.setSelectedIndex(0);
    }
    private void tblTutoriasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTutoriasMouseClicked

    }//GEN-LAST:event_tblTutoriasMouseClicked

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        try {
            if (cboDocente.getSelectedIndex() == 0 || cboCurso.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un Docente y un Curso");
                return;
            }

            if (txtHoraInicio.getText().isEmpty() || txtHoraFin.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar horas de inicio y fin");
                return;
            }

            Tutoria nuevaTutoria = new Tutoria(
                    txtCodigo.getText(),
                    (String) cboDocente.getSelectedItem(),
                    txtDocente.getText(),
                    (String) cboCurso.getSelectedItem(),
                    txtCurso.getText(),
                    txtHoraInicio.getText(),
                    txtHoraFin.getText(),
                    Integer.parseInt(txtCapacidad.getText()),
                    (String) cboEstado.getSelectedItem()
            );

            arbolTutorias.insertarTutoria(nuevaTutoria);
            cargarTablaTutorias();
            arbolTutorias.guardarTutoriasEnArchivo();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Tutoría registrada exitosamente");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Capacidad debe ser un número válido");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al registrar tutoría: " + e.getMessage());
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        try {
            int filaSeleccionada = tblTutorias.getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione una tutoría para actualizar");
                return;
            }

            String codigoDocenteOriginal = (String) tblTutorias.getValueAt(filaSeleccionada, 0);

            Tutoria tutoriaActualizada = new Tutoria(
                    txtCodigo.getText(),
                    (String) cboDocente.getSelectedItem(),
                    txtDocente.getText(),
                    (String) cboCurso.getSelectedItem(),
                    txtCurso.getText(),
                    txtHoraInicio.getText(),
                    txtHoraFin.getText(),
                    Integer.parseInt(txtCapacidad.getText()),
                    (String) cboEstado.getSelectedItem()
            );
            arbolTutorias.eliminarTutoria(codigoDocenteOriginal);

            arbolTutorias.insertarTutoria(tutoriaActualizada);

            arbolTutorias.guardarTutoriasEnArchivo(); // Añadir esta línea
            cargarTablaTutorias();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Tutoría actualizada exitosamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar tutoría: " + e.getMessage());
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            int filaSeleccionada = tblTutorias.getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione una tutoría para eliminar");
                return;
            }

            // Asegúrate de usar el índice correcto para el código de docente
            String codigoDocente = (String) tblTutorias.getValueAt(filaSeleccionada, 1); // Ajusta el índice según tu tabla

            // Verificar que el código no esté vacío
            if (codigoDocente == null || codigoDocente.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Código de docente inválido");
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro de eliminar esta tutoría?",
                    "Confirmar Eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                // Agregar validación adicional
                Tutoria tutoriaAEliminar = arbolTutorias.buscarTutoria(codigoDocente);

                if (tutoriaAEliminar != null) {
                    arbolTutorias.eliminarTutoria(codigoDocente);
                    cargarTablaTutorias();
                    limpiarCampos();
                    JOptionPane.showMessageDialog(this, "Tutoría eliminada exitosamente");
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró la tutoría");
                }
            }
        } catch (Exception e) {
            e.printStackTrace(); // Imprimir stack trace para depuración
            JOptionPane.showMessageDialog(this, "Error al eliminar tutoría: " + e.getMessage());
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarDocenteporCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarDocenteporCodigoActionPerformed
        String codigoTutoria = JOptionPane.showInputDialog(this, "Ingrese el código de la TUTORIA:");

        if (codigoTutoria != null && !codigoTutoria.trim().isEmpty()) {
            NodoTutoria nodoEncontrado = arbolTutorias.buscarTutoriaPorCodigo(codigoTutoria.trim());

            if (nodoEncontrado != null) {

                Tutoria tutoriaEncontrada = nodoEncontrado.getTutoria();

                txtCodigo.setText(tutoriaEncontrada.getCodigo());
                cboDocente.setSelectedItem(tutoriaEncontrada.getCodigoDocente());
                txtDocente.setText(tutoriaEncontrada.getApellido());
                cboCurso.setSelectedItem(tutoriaEncontrada.getCodigoCurso());
                txtCurso.setText(tutoriaEncontrada.getCurso());
                txtHoraInicio.setText(tutoriaEncontrada.getHoraInicio());
                txtHoraFin.setText(tutoriaEncontrada.getHoraFin());
                txtCapacidad.setText(String.valueOf((char) tutoriaEncontrada.getCapacidad()));
                cboEstado.setSelectedItem(tutoriaEncontrada.getEstado());

                JOptionPane.showMessageDialog(this, "Tutoría encontrada para el docente: " + codigoTutoria);
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró tutoría para el docente: " + codigoTutoria);
            }
        }
    }//GEN-LAST:event_btnBuscarDocenteporCodigoActionPerformed

    private void btnActualizarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTablaActionPerformed
        cargarTablaTutorias();
        JOptionPane.showMessageDialog(this, "Tabla actualizada exitosamente");
    }//GEN-LAST:event_btnActualizarTablaActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void txtCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCursoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCursoActionPerformed

    private void cboCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboCursoActionPerformed
        String codigoCurso = (String) cboCurso.getSelectedItem();
        if (codigoCurso != null) { // Verificar si el valor seleccionado no es nulo
            Curso curso = vectorCursos.obtenerCursoPorCodigo(codigoCurso);

            if (curso != null) {
                txtCurso.setText(curso.getAsignatura());
            } else {
                txtCurso.setText("Curso no encontrado");
            }
        }
    }//GEN-LAST:event_cboCursoActionPerformed

    private void cboDocenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboDocenteActionPerformed
        String codigoDocente = (String) cboDocente.getSelectedItem();
        if (codigoDocente != null) { // Verificar si el valor seleccionado no es nulo
            Docente docente = listaDocente.obtenerDocentePorCodigo(codigoDocente); // Buscar el docente por código

            if (docente != null) {
                txtDocente.setText(docente.getApellido());
            } else {
                txtDocente.setText("Docente no encontrado");
            }
        }
    }//GEN-LAST:event_cboDocenteActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        String codigoTutoria = txtCodigo.getText();
        String resultado = arbolTutorias.obtenerMatriculadosPorTutoria(codigoTutoria);
        JOptionPane.showMessageDialog(null, "Alumnos matriculados: " + resultado);
        txtCodigo.setText("");
    }//GEN-LAST:event_btnConsultarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnActualizarTabla;
    private javax.swing.JButton btnBuscarDocenteporCodigo;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboCurso;
    private javax.swing.JComboBox<String> cboDocente;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblTutorias;
    private javax.swing.JTextField txtCapacidad;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtCurso;
    private javax.swing.JTextField txtDocente;
    private javax.swing.JTextField txtHoraFin;
    private javax.swing.JTextField txtHoraInicio;
    // End of variables declaration//GEN-END:variables
}
