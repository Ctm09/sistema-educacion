package GUI;

import ArreglosListas.vectorCurso;
import Clases.*;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.PriorityQueue;
import javax.swing.JDesktopPane;
import javax.swing.JOptionPane;

public class FrmMenu extends javax.swing.JFrame {

    public PriorityQueue<ServicioPrioridad> colaDeNotificaciones = new PriorityQueue<>();
    public static JDesktopPane jDesktopPane_menu;
    frmRegistroAcciones registroFrame = new frmRegistroAcciones();
    frmMatricula matriculaFrame = new frmMatricula(registroFrame);
    public vectorCurso vectorCurso = new vectorCurso();

    public FrmMenu() {
        initComponents();
        this.setSize(new Dimension(1200, 700));
        this.setExtendedState(MAXIMIZED_BOTH);
        this.setLocationRelativeTo(null);

        this.setLayout(null);
        jDesktopPane_menu = new JDesktopPane();

        int ancho = java.awt.Toolkit.getDefaultToolkit().getScreenSize().width;

        int alto = java.awt.Toolkit.getDefaultToolkit().getScreenSize().height;
        this.jDesktopPane_menu.setBounds(0, 0, ancho, (alto - 110));
        this.add(jDesktopPane_menu);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenuItem_nuevoAlumno = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem_nuevoDocente = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem_nuevoCurso = new javax.swing.JMenuItem();
        jMenuItem_Examenes = new javax.swing.JMenuItem();
        jMenu9 = new javax.swing.JMenu();
        jMenuItem_Matricular = new javax.swing.JMenuItem();
        jMenu5 = new javax.swing.JMenu();
        jMenuItem_Tutorias = new javax.swing.JMenuItem();
        jMenuItem_Tutorias1 = new javax.swing.JMenuItem();
        jMenu6 = new javax.swing.JMenu();
        jMenuItem_RegitroMatriculas = new javax.swing.JMenuItem();
        jMenuItem_GestionNotas = new javax.swing.JMenuItem();
        jMenu7 = new javax.swing.JMenu();
        jMenuItem_ServicioAtencion = new javax.swing.JMenuItem();
        jMenuItem_AtencionGeneral = new javax.swing.JMenuItem();
        jMenu10 = new javax.swing.JMenu();
        jMenuItem_Salir = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SISTEMA EDUCATIVO");
        setBackground(new java.awt.Color(102, 255, 102));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jMenu3.setBorder(null);
        jMenu3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/alumno.png"))); // NOI18N
        jMenu3.setText("Alumno");
        jMenu3.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jMenu3.setMinimumSize(new java.awt.Dimension(150, 60));
        jMenu3.setPreferredSize(new java.awt.Dimension(150, 60));

        jMenuItem_nuevoAlumno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nuevo-cliente.png"))); // NOI18N
        jMenuItem_nuevoAlumno.setText("Nuevo Alumno");
        jMenuItem_nuevoAlumno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_nuevoAlumnoActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItem_nuevoAlumno);

        jMenuBar1.add(jMenu3);

        jMenu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/docente.png"))); // NOI18N
        jMenu1.setText("Docente");
        jMenu1.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jMenu1.setPreferredSize(new java.awt.Dimension(150, 50));

        jMenuItem_nuevoDocente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nuevo-cliente.png"))); // NOI18N
        jMenuItem_nuevoDocente.setText("Nuevo Docente");
        jMenuItem_nuevoDocente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_nuevoDocenteActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem_nuevoDocente);

        jMenuBar1.add(jMenu1);

        jMenu2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/curso.png"))); // NOI18N
        jMenu2.setText("Curso");
        jMenu2.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jMenu2.setPreferredSize(new java.awt.Dimension(150, 50));

        jMenuItem_nuevoCurso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nuevo-producto.png"))); // NOI18N
        jMenuItem_nuevoCurso.setText("Nuevo Curso");
        jMenuItem_nuevoCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_nuevoCursoActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem_nuevoCurso);

        jMenuItem_Examenes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nuevo-producto.png"))); // NOI18N
        jMenuItem_Examenes.setText("Examenes");
        jMenuItem_Examenes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_ExamenesActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem_Examenes);

        jMenuBar1.add(jMenu2);

        jMenu9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/matriculas.png"))); // NOI18N
        jMenu9.setText("Matriculas");
        jMenu9.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jMenu9.setPreferredSize(new java.awt.Dimension(170, 50));

        jMenuItem_Matricular.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reporte1.png"))); // NOI18N
        jMenuItem_Matricular.setText("Matricular");
        jMenuItem_Matricular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_MatricularActionPerformed(evt);
            }
        });
        jMenu9.add(jMenuItem_Matricular);

        jMenuBar1.add(jMenu9);

        jMenu5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tutoria.png"))); // NOI18N
        jMenu5.setText("Tutorias");
        jMenu5.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jMenu5.setPreferredSize(new java.awt.Dimension(150, 50));

        jMenuItem_Tutorias.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nuevo-producto.png"))); // NOI18N
        jMenuItem_Tutorias.setText("Gestion de Tutores");
        jMenuItem_Tutorias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_TutoriasActionPerformed(evt);
            }
        });
        jMenu5.add(jMenuItem_Tutorias);

        jMenuItem_Tutorias1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nuevo-producto.png"))); // NOI18N
        jMenuItem_Tutorias1.setText("Registro Tutorias");
        jMenuItem_Tutorias1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_Tutorias1ActionPerformed(evt);
            }
        });
        jMenu5.add(jMenuItem_Tutorias1);

        jMenuBar1.add(jMenu5);

        jMenu6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reporte.png"))); // NOI18N
        jMenu6.setText("Reportes");
        jMenu6.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jMenu6.setPreferredSize(new java.awt.Dimension(150, 50));

        jMenuItem_RegitroMatriculas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reporte1.png"))); // NOI18N
        jMenuItem_RegitroMatriculas.setText("Registro de Matriculas");
        jMenuItem_RegitroMatriculas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_RegitroMatriculasActionPerformed(evt);
            }
        });
        jMenu6.add(jMenuItem_RegitroMatriculas);

        jMenuItem_GestionNotas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reporte1.png"))); // NOI18N
        jMenuItem_GestionNotas.setText("GestionNotas");
        jMenuItem_GestionNotas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_GestionNotasActionPerformed(evt);
            }
        });
        jMenu6.add(jMenuItem_GestionNotas);

        jMenuBar1.add(jMenu6);

        jMenu7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/servicioAtencion.png"))); // NOI18N
        jMenu7.setText("S.A");
        jMenu7.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jMenu7.setPreferredSize(new java.awt.Dimension(150, 50));

        jMenuItem_ServicioAtencion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reporte1.png"))); // NOI18N
        jMenuItem_ServicioAtencion.setText("Atencion Prioritaria");
        jMenuItem_ServicioAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_ServicioAtencionActionPerformed(evt);
            }
        });
        jMenu7.add(jMenuItem_ServicioAtencion);

        jMenuItem_AtencionGeneral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reporte1.png"))); // NOI18N
        jMenuItem_AtencionGeneral.setText("Atencion General");
        jMenuItem_AtencionGeneral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_AtencionGeneralActionPerformed(evt);
            }
        });
        jMenu7.add(jMenuItem_AtencionGeneral);

        jMenuBar1.add(jMenu7);

        jMenu10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Salir.png"))); // NOI18N
        jMenu10.setText("Salir");
        jMenu10.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jMenu10.setPreferredSize(new java.awt.Dimension(150, 50));

        jMenuItem_Salir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/cerrar-sesion.png"))); // NOI18N
        jMenuItem_Salir.setText("Salir");
        jMenuItem_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_SalirActionPerformed(evt);
            }
        });
        jMenu10.add(jMenuItem_Salir);

        jMenuBar1.add(jMenu10);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem_nuevoCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_nuevoCursoActionPerformed
        frmCurso RegistroCursos = new frmCurso();
        jDesktopPane_menu.add(RegistroCursos);
        RegistroCursos.setVisible(true);
    }//GEN-LAST:event_jMenuItem_nuevoCursoActionPerformed

    private void jMenuItem_nuevoAlumnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_nuevoAlumnoActionPerformed
        frmAlumno RegsitroAlumnos = new frmAlumno();
        jDesktopPane_menu.add(RegsitroAlumnos);
        RegsitroAlumnos.setVisible(true);
    }//GEN-LAST:event_jMenuItem_nuevoAlumnoActionPerformed

    private void jMenuItem_nuevoDocenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_nuevoDocenteActionPerformed
        frmDocente RegistroDocentes = new frmDocente();
        jDesktopPane_menu.add(RegistroDocentes);
        RegistroDocentes.setVisible(true);
    }//GEN-LAST:event_jMenuItem_nuevoDocenteActionPerformed

    private void jMenuItem_RegitroMatriculasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_RegitroMatriculasActionPerformed
        frmRegistroAcciones registroFrame = new frmRegistroAcciones();
        jDesktopPane_menu.add(registroFrame);
        registroFrame.setVisible(true);
    }//GEN-LAST:event_jMenuItem_RegitroMatriculasActionPerformed

    private void jMenuItem_MatricularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_MatricularActionPerformed
        frmMatricula RegistroMatriculas = new frmMatricula(registroFrame);
        jDesktopPane_menu.add(RegistroMatriculas);
        RegistroMatriculas.setVisible(true);
    }//GEN-LAST:event_jMenuItem_MatricularActionPerformed

    private void jMenuItem_ServicioAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_ServicioAtencionActionPerformed
        frmServicioPrioridad prioritario = new frmServicioPrioridad(colaDeNotificaciones);
        jDesktopPane_menu.add(prioritario);
        prioritario.setVisible(true);
    }//GEN-LAST:event_jMenuItem_ServicioAtencionActionPerformed

    private void jMenuItem_AtencionGeneralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_AtencionGeneralActionPerformed
        frmServicioGeneral general = new frmServicioGeneral();
        jDesktopPane_menu.add(general);
        general.setVisible(true);
    }//GEN-LAST:event_jMenuItem_AtencionGeneralActionPerformed

    private void jMenuItem_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_SalirActionPerformed
        int opcion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea salir?", "Salir", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            this.dispose();
        }
    }//GEN-LAST:event_jMenuItem_SalirActionPerformed

    private void jMenuItem_ExamenesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_ExamenesActionPerformed
        ArrayList<Curso> listaDeCursos = vectorCurso.obtenerTodosLosCursos();  // Obtener objetos Curso

        if (listaDeCursos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay cursos disponibles.");
            return;
        }

        // Pasar lista de objetos Curso al formulario frmExamenes
        frmExamenes Examenes = new frmExamenes(listaDeCursos);
        jDesktopPane_menu.add(Examenes);
        Examenes.setVisible(true);
    }//GEN-LAST:event_jMenuItem_ExamenesActionPerformed

    private void jMenuItem_GestionNotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_GestionNotasActionPerformed
        frmGestiondeNotas Notas = new frmGestiondeNotas();
        jDesktopPane_menu.add(Notas);
        Notas.setVisible(true);
    }//GEN-LAST:event_jMenuItem_GestionNotasActionPerformed

    private void jMenuItem_TutoriasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_TutoriasActionPerformed
        frmTutoria tutorias = new frmTutoria();
        jDesktopPane_menu.add(tutorias);
        tutorias.setVisible(true);
    }//GEN-LAST:event_jMenuItem_TutoriasActionPerformed

    private void jMenuItem_Tutorias1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_Tutorias1ActionPerformed
        frmEstudiantesTutoria tuto = new frmEstudiantesTutoria();
        jDesktopPane_menu.add(tuto);
        tuto.setVisible(true);
    }//GEN-LAST:event_jMenuItem_Tutorias1ActionPerformed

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
            java.util.logging.Logger.getLogger(FrmMenu.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmMenu.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmMenu.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmMenu.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmMenu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu10;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenu jMenu6;
    private javax.swing.JMenu jMenu7;
    private javax.swing.JMenu jMenu9;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem_AtencionGeneral;
    private javax.swing.JMenuItem jMenuItem_Examenes;
    private javax.swing.JMenuItem jMenuItem_GestionNotas;
    private javax.swing.JMenuItem jMenuItem_Matricular;
    private javax.swing.JMenuItem jMenuItem_RegitroMatriculas;
    private javax.swing.JMenuItem jMenuItem_Salir;
    private javax.swing.JMenuItem jMenuItem_ServicioAtencion;
    private javax.swing.JMenuItem jMenuItem_Tutorias;
    private javax.swing.JMenuItem jMenuItem_Tutorias1;
    private javax.swing.JMenuItem jMenuItem_nuevoAlumno;
    private javax.swing.JMenuItem jMenuItem_nuevoCurso;
    private javax.swing.JMenuItem jMenuItem_nuevoDocente;
    // End of variables declaration//GEN-END:variables
}
