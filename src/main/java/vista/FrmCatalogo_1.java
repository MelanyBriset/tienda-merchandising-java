package vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import logica.GestorTienda;
import modelo.Producto;

public class FrmCatalogo extends javax.swing.JFrame {

    private final GestorTienda gestor;
    private DefaultTableModel modeloTabla;

    public FrmCatalogo(GestorTienda gestor) {
        this.gestor = gestor;
        initComponents();
        setLocationRelativeTo(null);
        aplicarEstiloModerno();
        configurarTabla();
        cargarCategorias();
        cargarTablaCatalogo("Todas");
    }

    private void aplicarEstiloModerno() {
     
        getContentPane().setBackground(new Color(239, 246, 255));
        
      
        pnlHeader.setBackground(new Color(15, 23, 42));
        pnlSubBarra.setBackground(new Color(30, 58, 138));

 
        pnlLogoBadge.setBackground(new Color(37, 99, 235));
        pnlLogoBadge.setBorder(BorderFactory.createLineBorder(new Color(96, 165, 250), 2));

    
        pnlFormulario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(4, 0, 0, 0, new Color(29, 78, 216)),
            BorderFactory.createLineBorder(new Color(191, 219, 254))
        ));

      
        pnlTabla.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(4, 0, 0, 0, new Color(2, 132, 199)),
            BorderFactory.createLineBorder(new Color(191, 219, 254))
        ));

      
        btnGuardarProducto.setBackground(new Color(37, 99, 235));
        btnGuardarProducto.setForeground(Color.WHITE);
        btnGuardarProducto.setFocusPainted(false);
        btnGuardarProducto.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));

     
        btnLimpiar.setBackground(new Color(219, 234, 254));
        btnLimpiar.setForeground(new Color(30, 58, 138));
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setBorder(BorderFactory.createLineBorder(new Color(147, 197, 253)));

      
        btnCerrar.setBackground(new Color(30, 41, 59));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
    }

    private void cargarCategorias() {
        String[] categorias = {
            "Vestimenta",
            "Materiales Escolares y Oficina",
            "Accesorios",
            "Bolsas y Empaques",
            "Productos Antiestrés"
        };
        cbCategoria.removeAllItems();
        cbFiltroCategoria.removeAllItems();
        cbFiltroCategoria.addItem("Todas");
        
        for (String cat : categorias) {
            cbCategoria.addItem(cat);
            cbFiltroCategoria.addItem(cat);
        }
        actualizarGuiaCaracteristicas();
    }

    private void actualizarGuiaCaracteristicas() {
        if (cbCategoria.getSelectedItem() == null) return;
        String cat = cbCategoria.getSelectedItem().toString();
        switch (cat) {
            case "Vestimenta" -> {
                lblDetalles.setText("▸ Características (Color, tela, talla)");
                lblEjemploDetalle.setText("Ej: Polo • Color: Azul Marino • Tela: Algodón Pima • Talla: M");
            }
            case "Materiales Escolares y Oficina" -> {
                lblDetalles.setText("▸ Características (Tipo, color, material/hojas)");
                lblEjemploDetalle.setText("Ej: Lapicero/Block • Tinta Azul • Cuerpo Metálico / 80 hojas");
            }
            case "Accesorios" -> {
                lblDetalles.setText("▸ Características (Material, forma, acabado)");
                lblEjemploDetalle.setText("Ej: Llavero • Metal cromado / Acrílico • Logo grabado láser");
            }
            case "Bolsas y Empaques" -> {
                lblDetalles.setText("▸ Características (Material, medidas, color asa)");
                lblEjemploDetalle.setText("Ej: Bolsa Notex con Asa • 35x40 cm • Gramaje 80g • Color Azul");
            }
            case "Productos Antiestrés" -> {
                lblDetalles.setText("▸ Características (Forma, material, color)");
                lblEjemploDetalle.setText("Ej: Pelota Antiestrés • Espuma PU suave • Color Celeste");
            }
            default -> {
                lblDetalles.setText("▸ Características a definir");
                lblEjemploDetalle.setText("Ej: Color, material, tamaño o presentación");
            }
        }
    }

    private void configurarTabla() {
        modeloTabla = new DefaultTableModel(
            new Object[]{"Código", "Categoría", "Producto", "Características Definidas", "Precio Unit.", "Stock"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblCatalogo.setModel(modeloTabla);
        tblCatalogo.setRowHeight(35);
        tblCatalogo.setShowGrid(false);
        tblCatalogo.setIntercellSpacing(new java.awt.Dimension(0, 1));
        tblCatalogo.setSelectionBackground(new Color(191, 219, 254));
        tblCatalogo.setSelectionForeground(new Color(30, 58, 138));
        
  
        tblCatalogo.getTableHeader().setBackground(new Color(30, 58, 138));
        tblCatalogo.getTableHeader().setForeground(Color.WHITE);
        tblCatalogo.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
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
                    case 1 -> {
                        setForeground(new Color(2, 132, 199));
                        setFont(new Font("Segoe UI", Font.BOLD, 12));
                        setHorizontalAlignment(JLabel.LEFT);
                    }
                    case 4, 5 -> {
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
        for (int i = 0; i < tblCatalogo.getColumnCount(); i++) {
            tblCatalogo.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
    }

    private void cargarTablaCatalogo(String filtroCategoria) {
        modeloTabla.setRowCount(0);
        int contador = 0;
        for (Producto p : gestor.getCatalogo()) {
            if (filtroCategoria.equals("Todas") || p.getCategoria().equalsIgnoreCase(filtroCategoria)) {
                modeloTabla.addRow(new Object[]{
                    p.getCodigo(),
                    "◆ " + p.getCategoria(),
                    p.getNombre(),
                    p.getDetalles(),
                    String.format("S/ %.2f", p.getPrecio()),
                    p.getStock() + " uds."
                });
                contador++;
            }
        }
        lblContadorItems.setText("◈ Mostrando " + contador + " producto(s) en inventario");
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDetalles.setText("");
        txtPrecio.setText("");
        spStock.setValue(0);
        cbCategoria.setSelectedIndex(0);
        txtCodigo.requestFocus();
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
        pnlFormulario = new javax.swing.JPanel();
        lblSecForm = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblCategoria = new javax.swing.JLabel();
        cbCategoria = new javax.swing.JComboBox<>();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblDetalles = new javax.swing.JLabel();
        txtDetalles = new javax.swing.JTextField();
        lblEjemploDetalle = new javax.swing.JLabel();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblStock = new javax.swing.JLabel();
        spStock = new javax.swing.JSpinner();
        btnGuardarProducto = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        pnlTabla = new javax.swing.JPanel();
        lblSecTabla = new javax.swing.JLabel();
        lblFiltrar = new javax.swing.JLabel();
        cbFiltroCategoria = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCatalogo = new javax.swing.JTable();
        lblContadorItems = new javax.swing.JLabel();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("BLUE MERCH | Catálogo por Categorías");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(15, 23, 42));

        lblLogoIcono.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblLogoIcono.setForeground(new java.awt.Color(255, 255, 255));
        lblLogoIcono.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogoIcono.setText("❖");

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
        lblTitulo.setText("Catálogo de Productos y Especificaciones");

        lblSubtitulo.setForeground(new java.awt.Color(147, 197, 253));
        lblSubtitulo.setText("Clasificación por línea de producto: Vestimenta, Escolares, Accesorios, Bolsas y Antiestrés");

        lblMarca.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(56, 189, 248));
        lblMarca.setText("BLUE MERCH • INVENTARIO");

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
        lblRuta.setText("✦ MÓDULO DE GESTIÓN  ▸  Registro de Nuevos Artículos y Control de Características");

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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlFormulario.setBackground(new java.awt.Color(255, 255, 255));

        lblSecForm.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSecForm.setForeground(new java.awt.Color(30, 58, 138));
        lblSecForm.setText("✦ Nuevo Producto");

        lblCodigo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCodigo.setForeground(new java.awt.Color(30, 64, 175));
        lblCodigo.setText("▸ Código Único (Ej. POL-01)");

        txtCodigo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCodigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoActionPerformed(evt);
            }
        });

        lblCategoria.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCategoria.setForeground(new java.awt.Color(30, 64, 175));
        lblCategoria.setText("▸ Categoría del Producto");

        cbCategoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbCategoriaActionPerformed(evt);
            }
        });

        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(30, 64, 175));
        lblNombre.setText("▸ Artículo (Polo, Llavero, Bolsa Notex...)");

        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        lblDetalles.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDetalles.setForeground(new java.awt.Color(30, 64, 175));
        lblDetalles.setText("▸ Características (Color, tela, talla)");

        txtDetalles.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        lblEjemploDetalle.setFont(new java.awt.Font("Segoe UI", 2, 11)); // NOI18N
        lblEjemploDetalle.setForeground(new java.awt.Color(2, 132, 199));
        lblEjemploDetalle.setText("Ej: Color Azul, Tela Algodón, Talla M");

        lblPrecio.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPrecio.setForeground(new java.awt.Color(30, 64, 175));
        lblPrecio.setText("▸ Precio (S/)");

        txtPrecio.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        lblStock.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStock.setForeground(new java.awt.Color(30, 64, 175));
        lblStock.setText("▸ Stock Inicial");

        spStock.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spStock.setModel(new javax.swing.SpinnerNumberModel(0, 0, 100000, 1));

        btnGuardarProducto.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnGuardarProducto.setText("✔ Registrar en Catálogo");
        btnGuardarProducto.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnGuardarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarProductoActionPerformed(evt);
            }
        });

        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLimpiar.setText("↺ Limpiar Formulario");
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlFormularioLayout = new javax.swing.GroupLayout(pnlFormulario);
        pnlFormulario.setLayout(pnlFormularioLayout);
        pnlFormularioLayout.setHorizontalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCodigo)
                    .addComponent(cbCategoria, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNombre)
                    .addComponent(txtDetalles)
                    .addComponent(btnGuardarProducto, javax.swing.GroupLayout.DEFAULT_SIZE, 275, Short.MAX_VALUE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlFormularioLayout.createSequentialGroup()
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSecForm)
                            .addComponent(lblCodigo)
                            .addComponent(lblCategoria)
                            .addComponent(lblNombre)
                            .addComponent(lblDetalles)
                            .addComponent(lblEjemploDetalle))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(pnlFormularioLayout.createSequentialGroup()
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPrecio)
                            .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblStock)
                            .addComponent(spStock))))
                .addGap(18, 18, 18))
        );
        pnlFormularioLayout.setVerticalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblSecForm)
                .addGap(12, 12, 12)
                .addComponent(lblCodigo)
                .addGap(4, 4, 4)
                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblCategoria)
                .addGap(4, 4, 4)
                .addComponent(cbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblNombre)
                .addGap(4, 4, 4)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblDetalles)
                .addGap(4, 4, 4)
                .addComponent(txtDetalles, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(lblEjemploDetalle)
                .addGap(10, 10, 10)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPrecio)
                    .addComponent(lblStock))
                .addGap(4, 4, 4)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spStock, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(btnGuardarProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pnlTabla.setBackground(new java.awt.Color(255, 255, 255));

        lblSecTabla.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSecTabla.setForeground(new java.awt.Color(3, 105, 161));
        lblSecTabla.setText("▤ Inventario Clasificado");

        lblFiltrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFiltrar.setForeground(new java.awt.Color(30, 58, 138));
        lblFiltrar.setText("▾ Filtrar Categoría:");

        cbFiltroCategoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbFiltroCategoriaActionPerformed(evt);
            }
        });

        tblCatalogo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Categoría", "Producto", "Características Definidas", "Precio Unit.", "Stock"
            }
        ));
        jScrollPane1.setViewportView(tblCatalogo);

        lblContadorItems.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblContadorItems.setForeground(new java.awt.Color(2, 132, 199));
        lblContadorItems.setText("◈ Mostrando 0 producto(s) en inventario");

        javax.swing.GroupLayout pnlTablaLayout = new javax.swing.GroupLayout(pnlTabla);
        pnlTabla.setLayout(pnlTablaLayout);
        pnlTablaLayout.setHorizontalGroup(
            pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTablaLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 660, Short.MAX_VALUE)
                    .addGroup(pnlTablaLayout.createSequentialGroup()
                        .addComponent(lblSecTabla)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblFiltrar)
                        .addGap(8, 8, 8)
                        .addComponent(cbFiltroCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlTablaLayout.createSequentialGroup()
                        .addComponent(lblContadorItems)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(18, 18, 18))
        );
        pnlTablaLayout.setVerticalGroup(
            pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTablaLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSecTabla)
                    .addComponent(lblFiltrar)
                    .addComponent(cbFiltroCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(lblContadorItems)
                .addGap(12, 12, 12))
        );

        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrar.setText("✕ Cerrar Ventana");
        btnCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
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
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnCerrar)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(pnlTabla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlSubBarra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnlFormulario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlTabla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbCategoriaActionPerformed
        actualizarGuiaCaracteristicas();
    }//GEN-LAST:event_cbCategoriaActionPerformed

    private void btnGuardarProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarProductoActionPerformed
        String codigo = txtCodigo.getText().trim().toUpperCase();
        String categoria = cbCategoria.getSelectedItem().toString();
        String nombre = txtNombre.getText().trim();
        String detalles = txtDetalles.getText().trim();
        String precioTxt = txtPrecio.getText().trim();
        int stock = (Integer) spStock.getValue();

        if (codigo.isEmpty() || nombre.isEmpty() || detalles.isEmpty() || precioTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos y especifique las características del producto.", "Campos Incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(precioTxt);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número válido (ej. 25.50).", "Formato Incorrecto", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (precio <= 0 || stock < 0) {
            JOptionPane.showMessageDialog(this, "El precio debe ser mayor a 0 y el stock no puede ser negativo.", "Datos Inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean registrado = gestor.registrarProducto(codigo, categoria, nombre, detalles, precio, stock);
        if (registrado) {
            JOptionPane.showMessageDialog(this, "Producto '" + nombre + "' registrado en " + categoria + ".", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
            cbFiltroCategoria.setSelectedItem("Todas");
            cargarTablaCatalogo("Todas");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "El código " + codigo + " ya existe en el catálogo.", "Código Duplicado", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnGuardarProductoActionPerformed

    private void cbFiltroCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFiltroCategoriaActionPerformed
        if (cbFiltroCategoria.getSelectedItem() != null && modeloTabla != null) {
            cargarTablaCatalogo(cbFiltroCategoria.getSelectedItem().toString());
        }
    }//GEN-LAST:event_cbFiltroCategoriaActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void txtCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnGuardarProducto;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> cbCategoria;
    private javax.swing.JComboBox<String> cbFiltroCategoria;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblContadorItems;
    private javax.swing.JLabel lblDetalles;
    private javax.swing.JLabel lblEjemploDetalle;
    private javax.swing.JLabel lblFiltrar;
    private javax.swing.JLabel lblLogoIcono;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblRuta;
    private javax.swing.JLabel lblSecForm;
    private javax.swing.JLabel lblSecTabla;
    private javax.swing.JLabel lblStock;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlLogoBadge;
    private javax.swing.JPanel pnlSubBarra;
    private javax.swing.JPanel pnlTabla;
    private javax.swing.JSpinner spStock;
    private javax.swing.JTable tblCatalogo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDetalles;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
