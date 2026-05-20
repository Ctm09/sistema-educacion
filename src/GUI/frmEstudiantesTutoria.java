package GUI;

import ArreglosListas.ArbolTutorias;
import ArreglosListas.ArrayAlumno;
import ArreglosListas.GestorReservas;
import ArreglosListas.NodoTutoria;
import Clases.Alumno;
import Clases.Reserva;
import Clases.Tutoria;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmEstudiantesTutoria extends javax.swing.JInternalFrame {

    ArrayAlumno arrayAlumnos;
    ArbolTutorias arbolTutorias;
    GestorReservas gestorReservas;

    public frmEstudiantesTutoria() {
        initComponents();
        arrayAlumnos = new ArrayAlumno();
        arbolTutorias = new ArbolTutorias();
        gestorReservas = new GestorReservas();
        cargarAlumnoComboBox();
        cargarTutoriaComboBox();
    }

    private void cargarAlumnoComboBox() {
        for (String codigo : arrayAlumnos.obtenerCodigosAlumnos()) {
            cboAlumno.addItem(codigo);
        }
    }

    private void cargarTutoriaComboBox() {
        cboTutoria.removeAllItems();
        cboTutoria.addItem("-- Seleccionar --");
        List<Tutoria> tutorias = arbolTutorias.obtenerTutoriasOrdenadas();
        for (Tutoria tutoria : tutorias) {
            cboTutoria.addItem(tutoria.getCodigo());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTutorias = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        txtHoraInicioTutoria = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtApellidoDocente = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnBuscarDocenteporCodigo = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        txtCursoTutoria = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();
        cboTutoria = new javax.swing.JComboBox<>();
        jLabel21 = new javax.swing.JLabel();
        txtHoraFinTutoria = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtCodigoRegistro = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        cboAlumno = new javax.swing.JComboBox<>();
        txtApellidoAlumno = new javax.swing.JTextField();
        btnBuscarAlumno1 = new javax.swing.JButton();
        btnActualizarTabla = new javax.swing.JButton();

        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setText("RESERVA DE TUTORIAS");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(410, 410, 410))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        tblTutorias.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "COD. REGISTRO", "COD. TUTOR", "TUTOR", "CURSO", "HORA INICIO", "HORA FIN", "COD. ESTUDIANTE", "NOMBRE ESTUDIANTE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, true, true, true, true, false, true, true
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
            tblTutorias.getColumnModel().getColumn(4).setResizable(false);
            tblTutorias.getColumnModel().getColumn(5).setResizable(false);
        }

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Estudiante"));

        jLabel14.setText("Codigo Registro:");

        jLabel15.setText("Curso:");

        btnRegistrar.setText("REGISTRAR");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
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

        jLabel19.setText("Hora Inicio:");

        txtCursoTutoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCursoTutoriaActionPerformed(evt);
            }
        });

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        cboTutoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Seleccionar --" }));
        cboTutoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTutoriaActionPerformed(evt);
            }
        });

        jLabel21.setText("Hora Fin:");

        jLabel16.setText("Tutoria:");

        jLabel17.setText("Estudiante:");

        cboAlumno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Seleccionar --" }));
        cboAlumno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboAlumnoActionPerformed(evt);
            }
        });

        btnBuscarAlumno1.setText("BuscarAlumno");
        btnBuscarAlumno1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarAlumno1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(147, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtCodigoRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(cboTutoria, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(txtApellidoDocente, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addGap(18, 18, 18)
                        .addComponent(txtHoraInicioTutoria, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel21)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtHoraFinTutoria, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(cboAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtApellidoAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCursoTutoria, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscarAlumno1, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(76, 76, 76))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(138, 138, 138)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnBuscarDocenteporCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE)
                                .addGap(4, 4, 4))
                            .addComponent(txtCodigoRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cboTutoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16)
                            .addComponent(txtApellidoDocente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCursoTutoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(txtHoraInicioTutoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21)
                    .addComponent(txtHoraFinTutoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17)
                    .addComponent(txtApellidoAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscarAlumno1))
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscarDocenteporCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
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
                .addGap(342, 342, 342)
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
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblTutoriasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTutoriasMouseClicked

    }//GEN-LAST:event_tblTutoriasMouseClicked

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        // Obtener los valores de los campos
        String codigoRegistro = txtCodigoRegistro.getText().trim();
        String codigoTutoria = (String) cboTutoria.getSelectedItem();
        String apellidoDocente = txtApellidoDocente.getText().trim();
        String curso = txtCursoTutoria.getText().trim();
        String horaInicio = txtHoraInicioTutoria.getText().trim();
        String horaFin = txtHoraFinTutoria.getText().trim();
        String codigoAlumno = (String) cboAlumno.getSelectedItem();
        String apellidoAlumno = txtApellidoAlumno.getText().trim();

        // Validar que los campos no estén vacíos
        if (codigoRegistro.isEmpty() || codigoTutoria == null || apellidoDocente.isEmpty()
                || curso.isEmpty() || horaInicio.isEmpty() || horaFin.isEmpty()
                || codigoAlumno == null || apellidoAlumno.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben estar llenos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar que las horas sean válidas (por ejemplo, formato HH:mm)
        if (!horaInicio.matches("^([01]\\d|2[0-3]):([0-5]\\d)$") || !horaFin.matches("^([01]\\d|2[0-3]):([0-5]\\d)$")) {
            JOptionPane.showMessageDialog(this, "El formato de hora debe ser HH:mm.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar que la hora de inicio sea anterior a la hora de fin
        if (horaInicio.compareTo(horaFin) >= 0) {
            JOptionPane.showMessageDialog(this, "La hora de inicio debe ser anterior a la hora de fin.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Crear el objeto Reserva
        Reserva nuevaReserva = new Reserva(codigoRegistro, codigoTutoria, apellidoDocente, curso, horaInicio, horaFin, codigoAlumno, apellidoAlumno);

        // Buscar la tutoría correspondiente
        NodoTutoria nodoTutoria = arbolTutorias.buscarTutoriaPorCodigo(codigoTutoria); // Ajuste aquí
        if (nodoTutoria == null) {
            JOptionPane.showMessageDialog(this, "La tutoría no existe. No se puede registrar la reserva.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Obtener el objeto Tutoria desde el NodoTutoria
        Tutoria tutoria = nodoTutoria.getTutoria();

        // Verificar la capacidad de la tutoría
        if (tutoria.getAlumnosMatriculados() >= tutoria.getCapacidad()) {
            JOptionPane.showMessageDialog(this, "La tutoría está llena. No se puede registrar la reserva.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Registrar la reserva
        gestorReservas.registrarReserva(nuevaReserva);

        // Actualizar los alumnos matriculados en la tutoría
        tutoria.setAlumnosMatriculados(tutoria.getAlumnosMatriculados() + 1);
        arbolTutorias.guardarTutoriasEnArchivo(); // Guardar el cambio en el archivo

        // Limpiar campos y actualizar la tabla
        limpiarCampos();
        actualizarTabla();
        JOptionPane.showMessageDialog(this, "Reserva registrada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int selectedRow = tblTutorias.getSelectedRow();
        if (selectedRow != -1) {
            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro de eliminar esta reserva?",
                    "Confirmar Eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                String codigoRegistro = tblTutorias.getValueAt(selectedRow, 0).toString();

                try {
                    gestorReservas.eliminarReserva(codigoRegistro);
                    limpiarCampos();
                    actualizarTabla();
                    JOptionPane.showMessageDialog(this, "Reserva eliminada exitosamente.");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this,
                            "Error al eliminar reserva: " + e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Por favor, selecciona una reserva para eliminar.",
                    "Selección Requerida",
                    JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarDocenteporCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarDocenteporCodigoActionPerformed
        String codigoRegistro = txtCodigoRegistro.getText().trim();

        if (codigoRegistro.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese un código de registro para buscar",
                    "Búsqueda Vacía",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Reserva reserva = gestorReservas.buscarReservaPorCodigo(codigoRegistro);

        if (reserva != null) {
            llenarCampos(reserva);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Reserva no encontrada.",
                    "Búsqueda Sin Resultados",
                    JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        }
    }//GEN-LAST:event_btnBuscarDocenteporCodigoActionPerformed

    private void btnActualizarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTablaActionPerformed
        actualizarTabla();
    }//GEN-LAST:event_btnActualizarTablaActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void txtCursoTutoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCursoTutoriaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCursoTutoriaActionPerformed

    private void cboTutoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTutoriaActionPerformed
        Object selectedItem = cboTutoria.getSelectedItem();
        if (selectedItem != null) {
            String codigoTutoria = selectedItem.toString();
            if (!codigoTutoria.equals("-- Seleccionar --")) {
                NodoTutoria nodoTutoria = arbolTutorias.buscarTutoriaPorCodigo(codigoTutoria);
                if (nodoTutoria != null) {
                    Tutoria tutoria = nodoTutoria.getTutoria();

                    txtApellidoDocente.setText(tutoria.getApellido());
                    txtCursoTutoria.setText(tutoria.getCurso());
                    txtHoraInicioTutoria.setText(tutoria.getHoraInicio());
                    txtHoraFinTutoria.setText(tutoria.getHoraFin());
                } else {
                    txtApellidoDocente.setText("No encontrado");
                    txtCursoTutoria.setText("No encontrado");
                    txtHoraInicioTutoria.setText("No encontrado");
                    txtHoraFinTutoria.setText("No encontrado");
                }
            }
        }
    }//GEN-LAST:event_cboTutoriaActionPerformed

    private void cboAlumnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboAlumnoActionPerformed
        String codigoAlumno = (String) cboAlumno.getSelectedItem();
        Alumno alumno = arrayAlumnos.obtenerAlumnoPorCodigo(codigoAlumno);
        if (alumno != null) {
            txtApellidoAlumno.setText(alumno.getApellido());
        } else {
            txtApellidoAlumno.setText("Alumno no encontrado");
        }
    }//GEN-LAST:event_cboAlumnoActionPerformed

    private void btnBuscarAlumno1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarAlumno1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarAlumno1ActionPerformed

    private Tutoria obtenerTutoriaPorCodigo(String codigoTutoria) {
        return arbolTutorias.buscarTutoria(codigoTutoria);
    }

    private void limpiarCampos() {
        txtCodigoRegistro.setText("");
        cboTutoria.setSelectedIndex(0);
        cboAlumno.setSelectedIndex(0);
        txtApellidoDocente.setText("");
        txtApellidoAlumno.setText("");
        txtCursoTutoria.setText("");
        txtHoraInicioTutoria.setText("");
        txtHoraFinTutoria.setText("");
    }

    private void actualizarTabla() {
        DefaultTableModel model = (DefaultTableModel) tblTutorias.getModel();
        model.setRowCount(0); // Limpiar la tabla

        for (Reserva reserva : gestorReservas.obtenerReservas()) {
            model.addRow(new Object[]{
                reserva.getCodigoRegistro(),
                reserva.getCodigoTutoria(),
                reserva.getTutorApellido(),
                reserva.getCurso(),
                reserva.getHoraInicio(),
                reserva.getHoraFin(),
                reserva.getCodigoAlumno(),
                reserva.getNombreAlumno()
            });
        }
    }

    private void llenarCampos(Reserva reserva) {
        cboTutoria.setSelectedItem(reserva.getCodigoTutoria());
        txtApellidoDocente.setText(reserva.getTutorApellido());
        txtCursoTutoria.setText(reserva.getCurso());
        txtHoraInicioTutoria.setText(reserva.getHoraInicio());
        txtHoraFinTutoria.setText(reserva.getHoraFin());
        cboAlumno.setSelectedItem(reserva.getCodigoAlumno());
        txtApellidoAlumno.setText(reserva.getNombreAlumno());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarTabla;
    private javax.swing.JButton btnBuscarAlumno1;
    private javax.swing.JButton btnBuscarDocenteporCodigo;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboAlumno;
    private javax.swing.JComboBox<String> cboTutoria;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblTutorias;
    private javax.swing.JTextField txtApellidoAlumno;
    private javax.swing.JTextField txtApellidoDocente;
    private javax.swing.JTextField txtCodigoRegistro;
    private javax.swing.JTextField txtCursoTutoria;
    private javax.swing.JTextField txtHoraFinTutoria;
    private javax.swing.JTextField txtHoraInicioTutoria;
    // End of variables declaration//GEN-END:variables
}
