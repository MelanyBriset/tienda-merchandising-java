package vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import logica.GestorTienda;
import modelo.Venta;

public class FrmHistorial extends javax.swing.JFrame {

    private final GestorTienda gestor;
    private DefaultTableModel modeloTabla;

    public FrmHistorial(GestorTienda gestor) {
        this.gestor = gestor;
        initComponents();
        setLocationRelativeTo(null);
        aplicarEstiloModerno();
        configurarTabla();
        cargarHistorial();
    }

    private void aplicarEstiloModerno() {
        getContentPane().setBackground(new Color(239, 246, 255));
        
        pnlHeader.setBackground(new Color(15, 23, 42));
        pnlSubBarra.setBackground(new Color(30, 58, 138));

        pnlLogoBadge.setBackground(new Color(2, 132, 199));
        pnlLogoBadge.setBorder(BorderFactory.createLineBorder(new Color(125, 211, 252), 2));

        // 3 tonos distintos de azul en las tarjetas KPI
        pnlCardVentas.setBorder(BorderFactory.createMatteBorder(1, 5, 1, 1, new Color(29, 78, 216)));     // Azul Real
        pnlCardUnidades.setBorder(BorderFactory.createMatteBorder(1, 5, 1, 1, new Color(2, 132, 199)));   // Azul Cielo
        pnlCardRecaudado.setBorder(BorderFactory.createMatteBorder(1, 5, 1, 1, new Color(14, 116, 144))); // Azul Petróleo / Teal

        pnlContenedorTabla.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(4, 0, 0, 0, new Color(30, 58, 138)),
            BorderFactory.createLineBorder(new Color(191, 219, 254))
        ));

        btnCerrar.setBackground(new Color(30, 41, 59));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
    }

    private void configurarTabla() {
        modeloTabla = new DefaultTableModel(
            new Object[]{"ID Venta", "Fecha y Hora", "Cliente", "Unidades", "Total Pagado", "Comprobante"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblHistorial.setModel(modeloTabla);
        tblHistorial.setRowHeight(35);
        tblHistorial.setShowGrid(false);
        tblHistorial.setIntercellSpacing(new java.awt.Dimension(0, 1));
        tblHistorial.setSelectionBackground(new Color(191, 219, 254));
        tblHistorial.setSelectionForeground(new Color(30, 58, 138));

        tblHistorial.getTableHeader().setBackground(new Color(30, 58, 138));
        tblHistorial.getTableHeader().setForeground(Color.WHITE);
        tblHistorial.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        DefaultTableCellRenderer renderer;
        renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 249, 255));
                }
                switch (column) {
                    case 5 -> {
                        setForeground(new Color(2, 132, 199));
                        setFont(new Font("Segoe UI", Font.BOLD, 12));
                        setHorizontalAlignment(JLabel.CENTER);
                    }
                    case 3, 4 -> {
                        setForeground(new Color(15, 23, 42));
                        setFont(new Font("Segoe UI", Font.BOLD, 12));
                        setHorizontalAlignment(JLabel.RIGHT);
                    }
                    default -> {
                        setForeground(new Color(30, 41, 59));
                        setFont(new Font("Segoe UI", Font.PLAIN, 12));
                        setHorizontalAlignment(JLabel.LEFT);
                    }
                }
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        };
        for (int i = 0; i < tblHistorial.getColumnCount(); i++) {
            tblHistorial.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
    }

    private void cargarHistorial() {
        modeloTabla.setRowCount(0);
        int totalVentas = 0;
        int totalUnidades = 0;

        for (Venta v : gestor.getHistorialVentas()) {
            modeloTabla.addRow(new Object[]{
                v.getIdVenta(),
                v.getFecha(),
                v.getCliente(),
                v.getTotalUnidades() + " uds.",
                String.format("S/ %.2f", v.getTotalPagado()),
                "✔ Emitido"
            });
            totalVentas++;
            totalUnidades += v.getTotalUnidades();
        }

        lblCantidadVentas.setText(String.valueOf(totalVentas));
        lblUnidadesVendidas.setText(totalUnidades + " uds.");
        lblTotalRecaudado.setText(String.format("S/ %.2f", gestor.calcularTotalRecaudado()));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        pnlLogoBadge = new javax.swing.JPanel();
        lblLogoIcono = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblMarca = new javax.swing.JLabel();
        pnlSubBarra = new javax.swing.JPanel();
        lblRuta = new javax.swing.JLabel();
        pnlCardVentas = new javax.swing.JPanel();
        lblTitVentas = new javax.swing.JLabel();
        lblCantidadVentas = new javax.swing.JLabel();
        pnlCardUnidades = new javax.swing.JPanel();
        lblTitUnidades = new javax.swing.JLabel();
        lblUnidadesVendidas = new javax.swing.JLabel();
        pnlCardRecaudado = new javax.swing.JPanel();
        lblTitRecaudado = new javax.swing.JLabel();
        lblTotalRecaudado = new javax.swing.JLabel();
        pnlContenedorTabla = new javax.swing.JPanel();
        lblSecTabla = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblHistorial = new javax.swing.JTable();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("BLUE MERCH | Historial de Ventas");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(15, 23, 42));

        lblLogoIcono.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblLogoIcono.setForeground(new java.awt.Color(255, 255, 255));
        lblLogoIcono.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogoIcono.setText("☰");

        javax.swing.GroupLayout pnlLogoBadgeLayout = new javax.swing.GroupLayout(pnlLogoBadge);
        pnlLogoBadge.setLayout(pnlLogoBadgeLayout);
        pnlLogoBadgeLayout.setHorizontalGroup(
            pnlLogoBadgeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblLogoIcono, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );
        pnlLogoBadgeLayout.setVerticalGroup(
            pnlLogoBadgeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblLogoIcono, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Historial de Ventas Realizadas");

        lblSubtitulo.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(147, 197, 253));
        lblSubtitulo.setText("Auditoría cronológica de comprobantes emitidos y resumen financiero");

        lblMarca.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(56, 189, 248));
        lblMarca.setText("BLUE MERCH • AUDITORÍA");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(pnlLogoBadge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSubtitulo)
                    .addComponent(lblTitulo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblMarca)
                .addGap(24, 24, 24))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(pnlLogoBadge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addGap(2, 2, 2)
                        .addComponent(lblSubtitulo))
                    .addComponent(lblMarca))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlSubBarra.setBackground(new java.awt.Color(30, 58, 138));

        lblRuta.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblRuta.setForeground(new java.awt.Color(219, 234, 254));
        lblRuta.setText("✦ CONTROL DE CAJA  ▸  Consolidado de Operaciones y Boletas Generadas");

        javax.swing.GroupLayout pnlSubBarraLayout = new javax.swing.GroupLayout(pnlSubBarra);
        pnlSubBarra.setLayout(pnlSubBarraLayout);
        pnlSubBarraLayout.setHorizontalGroup(
            pnlSubBarraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSubBarraLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblRuta)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlSubBarraLayout.setVerticalGroup(
            pnlSubBarraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSubBarraLayout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(lblRuta)
                .addContainerGap(6, Short.MAX_VALUE))
        );

        pnlCardVentas.setBackground(new java.awt.Color(255, 255, 255));

        lblTitVentas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTitVentas.setForeground(new java.awt.Color(30, 64, 175));
        lblTitVentas.setText("▣ Ventas Realizadas");

        lblCantidadVentas.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblCantidadVentas.setForeground(new java.awt.Color(15, 23, 42));
        lblCantidadVentas.setText("0");

        javax.swing.GroupLayout pnlCardVentasLayout = new javax.swing.GroupLayout(pnlCardVentas);
        pnlCardVentas.setLayout(pnlCardVentasLayout);
        pnlCardVentasLayout.setHorizontalGroup(
            pnlCardVentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardVentasLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlCardVentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCantidadVentas)
                    .addComponent(lblTitVentas))
                .addContainerGap(145, Short.MAX_VALUE))
        );
        pnlCardVentasLayout.setVerticalGroup(
            pnlCardVentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardVentasLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitVentas)
                .addGap(6, 6, 6)
                .addComponent(lblCantidadVentas)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlCardUnidades.setBackground(new java.awt.Color(255, 255, 255));

        lblTitUnidades.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTitUnidades.setForeground(new java.awt.Color(2, 132, 199));
        lblTitUnidades.setText("◈ Unidades Vendidas");

        lblUnidadesVendidas.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblUnidadesVendidas.setForeground(new java.awt.Color(15, 23, 42));
        lblUnidadesVendidas.setText("0 uds.");

        javax.swing.GroupLayout pnlCardUnidadesLayout = new javax.swing.GroupLayout(pnlCardUnidades);
        pnlCardUnidades.setLayout(pnlCardUnidadesLayout);
        pnlCardUnidadesLayout.setHorizontalGroup(
            pnlCardUnidadesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardUnidadesLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlCardUnidadesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblUnidadesVendidas)
                    .addComponent(lblTitUnidades))
                .addContainerGap(138, Short.MAX_VALUE))
        );
        pnlCardUnidadesLayout.setVerticalGroup(
            pnlCardUnidadesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardUnidadesLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitUnidades)
                .addGap(6, 6, 6)
                .addComponent(lblUnidadesVendidas)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlCardRecaudado.setBackground(new java.awt.Color(255, 255, 255));

        lblTitRecaudado.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTitRecaudado.setForeground(new java.awt.Color(14, 116, 144));
        lblTitRecaudado.setText("▲ Total Recaudado");

        lblTotalRecaudado.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTotalRecaudado.setForeground(new java.awt.Color(3, 105, 161));
        lblTotalRecaudado.setText("S/ 0.00");

        javax.swing.GroupLayout pnlCardRecaudadoLayout = new javax.swing.GroupLayout(pnlCardRecaudado);
        pnlCardRecaudado.setLayout(pnlCardRecaudadoLayout);
        pnlCardRecaudadoLayout.setHorizontalGroup(
            pnlCardRecaudadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardRecaudadoLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlCardRecaudadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalRecaudado)
                    .addComponent(lblTitRecaudado))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        pnlCardRecaudadoLayout.setVerticalGroup(
            pnlCardRecaudadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardRecaudadoLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitRecaudado)
                .addGap(6, 6, 6)
                .addComponent(lblTotalRecaudado)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlContenedorTabla.setBackground(new java.awt.Color(255, 255, 255));

        lblSecTabla.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSecTabla.setForeground(new java.awt.Color(30, 58, 138));
        lblSecTabla.setText("▤ Registro Detallado de Comprobantes");

        tblHistorial.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        tblHistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID Venta", "Fecha y Hora", "Cliente", "Unidades", "Total Pagado", "Comprobante"}
        ));
        jScrollPane1.setViewportView(tblHistorial);

        javax.swing.GroupLayout pnlContenedorTablaLayout = new javax.swing.GroupLayout(pnlContenedorTabla);
        pnlContenedorTabla.setLayout(pnlContenedorTablaLayout);
        pnlContenedorTablaLayout.setHorizontalGroup(
            pnlContenedorTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlContenedorTablaLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlContenedorTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(pnlContenedorTablaLayout.createSequentialGroup()
                        .addComponent(lblSecTabla)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(18, 18, 18))
        );
        pnlContenedorTablaLayout.setVerticalGroup(
            pnlContenedorTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlContenedorTablaLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblSecTabla)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrar.setText("✕ Cerrar Ventana");
        btnCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlSubBarra, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnCerrar)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pnlContenedorTabla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(pnlCardVentas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(16, 16, 16)
                            .addComponent(pnlCardUnidades, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(16, 16, 16)
                            .addComponent(pnlCardRecaudado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlSubBarra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlCardVentas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlCardUnidades, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlCardRecaudado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(pnlContenedorTabla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCantidadVentas;
    private javax.swing.JLabel lblLogoIcono;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblRuta;
    private javax.swing.JLabel lblSecTabla;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitRecaudado;
    private javax.swing.JLabel lblTitUnidades;
    private javax.swing.JLabel lblTitVentas;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotalRecaudado;
    private javax.swing.JLabel lblUnidadesVendidas;
    private javax.swing.JPanel pnlCardRecaudado;
    private javax.swing.JPanel pnlCardUnidades;
    private javax.swing.JPanel pnlCardVentas;
    private javax.swing.JPanel pnlContenedorTabla;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlLogoBadge;
    private javax.swing.JPanel pnlSubBarra;
    private javax.swing.JTable tblHistorial;
    // End of variables declaration//GEN-END:variables
}
