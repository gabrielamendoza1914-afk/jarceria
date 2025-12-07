/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package jarceria;


import java.util.List;
import javax.swing.table.DefaultTableModel;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import javax.swing.JOptionPane;
import java.io.FileOutputStream;



public class Inventario extends javax.swing.JPanel {

      public Inventario() {
        initComponents();
        cargarTablaTodos();
        
    }

    // ===========================================================
    // LLENAR TABLA
    // ===========================================================
    private void llenarTabla(List<Producto> lista) {

        DefaultTableModel model = (DefaultTableModel) TablaProductos.getModel();
        model.setRowCount(0); // limpia tabla

        for (Producto p : lista) {
            model.addRow(new Object[]{
                p.getCodigo(),
                p.getNombre(),
                p.getMarca(),
                p.getDescripcion(),
                p.getUnidades(),
                p.getEstado() ? "Activo" : "Descontinuado"  // ← boolean funciona perfecto
            });
        }
    }

 
    // CARGAR TODOS LOS PRODUCTOS
  
    private void cargarTablaTodos() {
        List<Producto> lista = productosCSV.leerProductos();
        llenarTabla(lista);
    }


    // FILTRAR SOLO ACTIVOS
  
    private void cargarActivos() {
        List<Producto> lista = productosCSV.leerProductos();

        // Mantener solo los que estado == true
        lista.removeIf(p -> !p.getEstado());

        llenarTabla(lista);
    }


    // FILTRAR SOLO DESCONTINUADOS
  
    private void cargarDescontinuados() {
        List<Producto> lista = productosCSV.leerProductos();

        // Mantener solo los que estado == false
        lista.removeIf(p -> p.getEstado());

        llenarTabla(lista);
    }private void generarPDFDesdeTabla() {
        try {
            if (TablaProductos.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No hay datos en la tabla para generar PDF.");
                return;
            }

            Document doc = new Document();
            String ruta = "InventarioProductos.pdf";

            PdfWriter.getInstance(doc, new FileOutputStream(ruta));
            doc.open();

            Paragraph titulo = new Paragraph(
                    "Reporte de Productos\n\n",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18)
            );
            titulo.setAlignment(Element.ALIGN_CENTER);
            doc.add(titulo);

            int columnas = TablaProductos.getColumnCount();
            PdfPTable pdfTable = new PdfPTable(columnas);
            pdfTable.setWidthPercentage(100);

            for (int i = 0; i < columnas; i++) {
                pdfTable.addCell(TablaProductos.getColumnName(i));
            }

            for (int fila = 0; fila < TablaProductos.getRowCount(); fila++) {
                for (int col = 0; col < columnas; col++) {
                    Object valor = TablaProductos.getValueAt(fila, col);
                    pdfTable.addCell(valor != null ? valor.toString() : "");
                }
            }

            doc.add(pdfTable);
            doc.close();

            JOptionPane.showMessageDialog(this, "PDF generado correctamente en:\n" + ruta);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error generando PDF:\n" + e.getMessage());
        }
    }
    



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup2 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Todos = new javax.swing.JRadioButton();
        Activos = new javax.swing.JRadioButton();
        Descontinuados = new javax.swing.JRadioButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaProductos = new javax.swing.JTable();
        Actualizar = new javax.swing.JButton();
        Exportar = new javax.swing.JButton();

        jLabel1.setText("Inventario");

        jLabel2.setText("Mostar por:");

        buttonGroup2.add(Todos);
        Todos.setText("Todos los productos");

        buttonGroup2.add(Activos);
        Activos.setText("Solo productos activos");

        buttonGroup2.add(Descontinuados);
        Descontinuados.setText("Solo productos descontinuados");

        TablaProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Codigo", "Nombre", "Marca", "Descripcion", "Existencias"
            }
        ));
        jScrollPane1.setViewportView(TablaProductos);

        Actualizar.setText("Actualizar lista");
        Actualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ActualizarActionPerformed(evt);
            }
        });

        Exportar.setText("Exportar PDF");
        Exportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExportarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(157, 157, 157)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Todos)
                            .addComponent(jLabel2)
                            .addComponent(Activos)
                            .addComponent(Descontinuados)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 523, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(183, 183, 183)
                        .addComponent(Actualizar)
                        .addGap(69, 69, 69)
                        .addComponent(Exportar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addGap(9, 9, 9)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Todos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Activos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Descontinuados)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Actualizar)
                    .addComponent(Exportar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void ActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ActualizarActionPerformed
                                                    
    List<Producto> lista = productosCSV.leerProductos();
    llenarTabla(lista);
    JOptionPane.showMessageDialog(this, "Lista actualizada.");


    }//GEN-LAST:event_ActualizarActionPerformed

    private void ExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExportarActionPerformed
                                                   
       generarPDFDesdeTabla();


    }//GEN-LAST:event_ExportarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton Activos;
    private javax.swing.JButton Actualizar;
    private javax.swing.JRadioButton Descontinuados;
    private javax.swing.JButton Exportar;
    private javax.swing.JTable TablaProductos;
    private javax.swing.JRadioButton Todos;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
