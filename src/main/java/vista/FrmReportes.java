package vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import logica.GestorTienda;
import modelo.Producto;
import modelo.Venta;

public class FrmReportes extends javax.swing.JFrame {

    private final GestorTienda gestor;
    private DefaultTableModel modeloTabla;

    public FrmReportes(GestorTienda gestor) {
        this.gestor = gestor;
        initComponents();
        setLocationRelativeTo(null);
        aplicarEstiloModerno();
        configurarTabla();
        cargarCategorias();
        generarReporteDetallado("Todas (Reporte General)");
    }

    private void aplicarEstiloModerno() {
        getContentPane().setBackground(new Color(239, 246, 255));
        
        pnlHeader.setBackground(new Color(15, 23, 42));
        pnlSubBarra.setBackground(new Color(30, 58, 138));

        pnlLogoBadge.setBackground(new Color(14, 165, 233));
        pnlLogoBadge.setBorder(BorderFactory.createLineBorder(new Color(186, 230, 253), 2));

        
        pnlCardProductos.setBorder(BorderFactory.createMatteBorder(1, 5, 1, 1, new Color(37, 99, 235)));
        pnlCardVendidos.setBorder(BorderFactory.createMatteBorder(1, 5, 1, 1, new Color(2, 132, 199)));
        pnlCardRecaudado.setBorder(BorderFactory.createMatteBorder(1, 5, 1, 1, new Color(14, 116, 144)));

        pnlBarraFiltro.setBorder(BorderFactory.createLineBorder(new Color(191, 219, 254)));
        pnlTabla.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(4, 0, 0, 0, new Color(2, 132, 199)),
            BorderFactory.createLineBorder(new Color(191, 219, 254))
        ));

        btnActualizar.setBackground(new Color(29, 78, 216));
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.setFocusPainted(false);
        btnActualizar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        btnCerrar.setBackground(new Color(30, 41, 59));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
    }

    private void cargarCategorias() {
        cbFiltroCategoria.removeAllItems();
        cbFiltroCategoria.addItem("Todas (Reporte General)");
        cbFiltroCategoria.addItem("Vestimenta");
        cbFiltroCategoria.addItem("Materiales Escolares y Oficina");
        cbFiltroCategoria.addItem("Accesorios");
        cbFiltroCategoria.addItem("Bolsas y Empaques");
        cbFiltroCategoria.addItem("Productos Antiestrés");
    }

    private void configurarTabla() {
        modeloTabla = new DefaultTableModel(
            new Object[]{
                "Categoría",
                "Producto",
                "Características (Talla/Color/Material)",
                "Precio Unit.",
                "Estado de Ventas",
                "Total Recaudado"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblReporteGeneral.setModel(modeloTabla);
        tblReporteGeneral.setRowHeight(36);
        tblReporteGeneral.setShowGrid(false);
        tblReporteGeneral.setIntercellSpacing(new java.awt.Dimension(0, 1));
        tblReporteGeneral.setSelectionBackground(new Color(191, 219, 254));
        tblReporteGeneral.setSelectionForeground(new Color(30, 58, 138));

        tblReporteGeneral.getTableHeader().setBackground(new Color(30, 58, 138));
        tblReporteGeneral.getTableHeader().setForeground(Color.WHITE);
        tblReporteGeneral.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String texto = value != null ? value.toString() : "";

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 249, 255));
                }

                switch (column) {
                    case 0 -> {
                        setForeground(new Color(29, 78, 216));
                        setFont(new Font("Segoe UI", Font.BOLD, 12));
                        setHorizontalAlignment(JLabel.LEFT);
                    }
                    case 4 -> {
                        setHorizontalAlignment(JLabel.CENTER);
                        if (texto.startsWith("0 vendidos")) {
                            setForeground(new Color(185, 28, 28));
                            setFont(new Font("Segoe UI", Font.BOLD, 12));
                        } else {
                            setForeground(new Color(3, 105, 161));
                            setFont(new Font("Segoe UI", Font.BOLD, 12));
                        }
                    }
                    case 3, 5 -> {
                        setHorizontalAlignment(JLabel.RIGHT);
                        if (texto.equals("S/ 0.00")) {
                            setForeground(new Color(148, 163, 184));
                            setFont(new Font("Segoe UI", Font.PLAIN, 12));
                        } else {
                            setForeground(new Color(15, 23, 42));
                            setFont(new Font("Segoe UI", Font.BOLD, 12));
                        }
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

        for (int i = 0; i < tblReporteGeneral.getColumnCount(); i++) {
            tblReporteGeneral.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
    }

    private void generarReporteDetallado(String filtroCategoria) {
        modeloTabla.setRowCount(0);

        List<Producto> catalogo = gestor.getCatalogo();
        List<Venta> ventas = gestor.getHistorialVentas();

        int productosEvaluados = 0;
        int totalUnidadesVendidas = 0;
        double recaudacionTotal = 0.0;

        for (Producto p : catalogo) {
            if (!filtroCategoria.equals("Todas (Reporte General)")
                    && !p.getCategoria().equalsIgnoreCase(filtroCategoria)) {
                continue;
            }

            int unidadesProducto = 0;
            double montoProducto = 0.0;

            for (Venta v : ventas) {
                if (v.getCodigoProducto().equalsIgnoreCase(p.getCodigo())) {
                    unidadesProducto += v.getTotalUnidades();
                    montoProducto += v.getTotalPagado();
                }
            }

            String estadoVentas = (unidadesProducto == 0)
                    ? "0 vendidos"
                    : unidadesProducto + " vendidos";

            modeloTabla.addRow(new Object[]{
                "◆ " + p.getCategoria(),
                p.getNombre() + " [" + p.getCodigo() + "]",
                p.getDetalles(),
                String.format("S/ %.2f", p.getPrecio()),
                estadoVentas,
                String.format("S/ %.2f", montoProducto)
            });

            productosEvaluados++;
            totalUnidadesVendidas += unidadesProducto;
            recaudacionTotal += montoProducto;
        }

        lblTotalProductos.setText(productosEvaluados + " ítems");
        lblTotalUnidades.setText(totalUnidadesVendidas + " vendidos");
        lblTotalRecaudado.setText(String.format("S/ %.2f", recaudacionTotal));

        if (productosEvaluados == 0) {
            lblEstadoReporte.setText("⚠ Sin productos en esta categoría (Total: S/ 0.00)");
            lblEstadoReporte.setForeground(new Color(185, 28, 28));
        } else if (totalUnidadesVendidas == 0) {
            lblEstadoReporte.setText("● Reporte generado: 0 vendidos (Recaudación: S/ 0.00)");
            lblEstadoReporte.setForeground(new Color(3, 105, 161));
        } else {
            lblEstadoReporte.setText("✔ Desglose detallado por categoría, artículo y características");
            lblEstadoReporte.setForeground(new Color(29, 78, 216));
        }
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
        pnlBarraFiltro = new javax.swing.JPanel();
        lblFiltrar = new javax.swing.JLabel();
        cbFiltroCategoria = new javax.swing.JComboBox<>();
        btnActualizar = new javax.swing.JButton();
        lblEstadoReporte = new javax.swing.JLabel();
        pnlCardProductos = new javax.swing.JPanel();
        lblTitProd = new javax.swing.JLabel();
        lblTotalProductos = new javax.swing.JLabel();
        pnlCardVendidos = new javax.swing.JPanel();
        lblTitVend = new javax.swing.JLabel();
        lblTotalUnidades = new javax.swing.JLabel();
        pnlCardRecaudado = new javax.swing.JPanel();
        lblTitRec = new javax.swing.JLabel();
        lblTotalRecaudado = new javax.swing.JLabel();
        pnlTabla = new javax.swing.JPanel();
        lblSecTabla = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReporteGeneral = new javax.swing.JTable();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("BLUE MERCH | Reporte General Especificado");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(15, 23, 42));

        lblLogoIcono.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblLogoIcono.setForeground(new java.awt.Color(255, 255, 255));
        lblLogoIcono.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogoIcono.setText("◈");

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
        lblTitulo.setText("Reporte General y Especificado por Categoría");

        lblSubtitulo.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(147, 197, 253));
        lblSubtitulo.setText("Detalle por Categoría • Producto • Características (Talla/Color/Material) • Estado (0 vendidos)");

        lblMarca.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(56, 189, 248));
        lblMarca.setText("BLUE MERCH • ANALÍTICA");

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
        lblRuta.setText("✦ INTELIGENCIA COMERCIAL  ▸  Rendimiento Individual por Línea y Especificación");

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

        pnlBarraFiltro.setBackground(new java.awt.Color(255, 255, 255));

        lblFiltrar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblFiltrar.setForeground(new java.awt.Color(30, 58, 138));
        lblFiltrar.setText("▾ Seleccionar Vista:");

        cbFiltroCategoria.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        cbFiltroCategoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbFiltroCategoriaActionPerformed(evt);
            }
        });

        btnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnActualizar.setText("↻ Actualizar Reporte");
        btnActualizar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        lblEstadoReporte.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblEstadoReporte.setForeground(new java.awt.Color(29, 78, 216));
        lblEstadoReporte.setText("✔ Desglose detallado listo");

        javax.swing.GroupLayout pnlBarraFiltroLayout = new javax.swing.GroupLayout(pnlBarraFiltro);
        pnlBarraFiltro.setLayout(pnlBarraFiltroLayout);
        pnlBarraFiltroLayout.setHorizontalGroup(
            pnlBarraFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBarraFiltroLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblFiltrar)
                .addGap(10, 10, 10)
                .addComponent(cbFiltroCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btnActualizar)
                .addGap(18, 18, 18)
                .addComponent(lblEstadoReporte)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlBarraFiltroLayout.setVerticalGroup(
            pnlBarraFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBarraFiltroLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlBarraFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFiltrar)
                    .addComponent(cbFiltroCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstadoReporte))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pnlCardProductos.setBackground(new java.awt.Color(255, 255, 255));

        lblTitProd.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTitProd.setForeground(new java.awt.Color(29, 78, 216));
        lblTitProd.setText("◈ Productos Especificados");

        lblTotalProductos.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTotalProductos.setForeground(new java.awt.Color(15, 23, 42));
        lblTotalProductos.setText("0 ítems");

        javax.swing.GroupLayout pnlCardProductosLayout = new javax.swing.GroupLayout(pnlCardProductos);
        pnlCardProductos.setLayout(pnlCardProductosLayout);
        pnlCardProductosLayout.setHorizontalGroup(
            pnlCardProductosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardProductosLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlCardProductosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalProductos)
                    .addComponent(lblTitProd))
                .addContainerGap(135, Short.MAX_VALUE))
        );
        pnlCardProductosLayout.setVerticalGroup(
            pnlCardProductosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardProductosLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitProd)
                .addGap(6, 6, 6)
                .addComponent(lblTotalProductos)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlCardVendidos.setBackground(new java.awt.Color(255, 255, 255));

        lblTitVend.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTitVend.setForeground(new java.awt.Color(2, 132, 199));
        lblTitVend.setText("▣ Total Unidades Colocadas");

        lblTotalUnidades.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTotalUnidades.setForeground(new java.awt.Color(15, 23, 42));
        lblTotalUnidades.setText("0 vendidos");

        javax.swing.GroupLayout pnlCardVendidosLayout = new javax.swing.GroupLayout(pnlCardVendidos);
        pnlCardVendidos.setLayout(pnlCardVendidosLayout);
        pnlCardVendidosLayout.setHorizontalGroup(
            pnlCardVendidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardVendidosLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlCardVendidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalUnidades)
                    .addComponent(lblTitVend))
                .addContainerGap(130, Short.MAX_VALUE))
        );
        pnlCardVendidosLayout.setVerticalGroup(
            pnlCardVendidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardVendidosLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitVend)
                .addGap(6, 6, 6)
                .addComponent(lblTotalUnidades)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlCardRecaudado.setBackground(new java.awt.Color(255, 255, 255));

        lblTitRec.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTitRec.setForeground(new java.awt.Color(14, 116, 144));
        lblTitRec.setText("▲ Ingresos Totales");

        lblTotalRecaudado.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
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
                    .addComponent(lblTitRec))
                .addContainerGap(165, Short.MAX_VALUE))
        );
        pnlCardRecaudadoLayout.setVerticalGroup(
            pnlCardRecaudadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardRecaudadoLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitRec)
                .addGap(6, 6, 6)
                .addComponent(lblTotalRecaudado)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlTabla.setBackground(new java.awt.Color(255, 255, 255));

        lblSecTabla.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSecTabla.setForeground(new java.awt.Color(3, 105, 161));
        lblSecTabla.setText("▤ Desglose Especificado por Categoría, Artículo y Características");

        tblReporteGeneral.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        tblReporteGeneral.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Categoría", "Producto", "Características (Talla/Color/Material)", "Precio Unit.", "Estado de Ventas", "Total Recaudado"}
        ));
        jScrollPane1.setViewportView(tblReporteGeneral);

        javax.swing.GroupLayout pnlTablaLayout = new javax.swing.GroupLayout(pnlTabla);
        pnlTabla.setLayout(pnlTablaLayout);
        pnlTablaLayout.setHorizontalGroup(
            pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTablaLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(pnlTablaLayout.createSequentialGroup()
                        .addComponent(lblSecTabla)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(18, 18, 18))
        );
        pnlTablaLayout.setVerticalGroup(
            pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTablaLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblSecTabla)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                        .addComponent(pnlBarraFiltro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(pnlCardProductos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(16, 16, 16)
                            .addComponent(pnlCardVendidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(16, 16, 16)
                            .addComponent(pnlCardRecaudado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(pnlTabla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlSubBarra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(pnlBarraFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlCardProductos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlCardVendidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlCardRecaudado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(pnlTabla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbFiltroCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFiltroCategoriaActionPerformed
        if (cbFiltroCategoria.getSelectedItem() != null && modeloTabla != null) {
            generarReporteDetallado(cbFiltroCategoria.getSelectedItem().toString());
        }
    }//GEN-LAST:event_cbFiltroCategoriaActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        if (cbFiltroCategoria.getSelectedItem() != null) {
            generarReporteDetallado(cbFiltroCategoria.getSelectedItem().toString());
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JComboBox<String> cbFiltroCategoria;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEstadoReporte;
    private javax.swing.JLabel lblFiltrar;
    private javax.swing.JLabel lblLogoIcono;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblRuta;
    private javax.swing.JLabel lblSecTabla;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitProd;
    private javax.swing.JLabel lblTitRec;
    private javax.swing.JLabel lblTitVend;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotalProductos;
    private javax.swing.JLabel lblTotalRecaudado;
    private javax.swing.JLabel lblTotalUnidades;
    private javax.swing.JPanel pnlBarraFiltro;
    private javax.swing.JPanel pnlCardProductos;
    private javax.swing.JPanel pnlCardRecaudado;
    private javax.swing.JPanel pnlCardVendidos;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlLogoBadge;
    private javax.swing.JPanel pnlSubBarra;
    private javax.swing.JPanel pnlTabla;
    private javax.swing.JTable tblReporteGeneral;
    // End of variables declaration//GEN-END:variables
}
