import javax.swing.*;
import java.awt.*;

public class carpinteria extends JFrame {
    
    // VARIABLES DE COSTOS (Modificables desde la interfaz)
    private double cMarcoML = 180.0, cBatienteML = 45.0, cChambranaML = 60.0;
    private double cTablaBastidor = 450.0, cTableroM2 = 2800.0;
    private double cTriplay3mm = 350.0, cTriplay6mm = 580.0, cTriplay9mm = 720.0, cTriplay12mm = 950.0;

    // Componentes Interfaz
    private JComboBox<String> comboTipo, comboGrosor;
    private JTextField txtAncho, txtAlto, txtCantidad;
    private JLabel lblResultado;
    
    // Campos de edición de costos
    private JTextField fMarco, fBatiente, fChambrana, fBastidor, fTablero, f3mm, f6mm, f9mm, f12mm;

    public carpinteria() {
        setTitle("Sistema de Carpintería - Control de Costos y Materiales");
        setSize(650, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        // --- PESTAÑA 1: COTIZADOR ---
        JPanel pCotizador = new JPanel(new BorderLayout(10, 10));
        pCotizador.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JPanel gridInput = new JPanel(new GridLayout(6, 2, 5, 5));
        gridInput.add(new JLabel("Modelo:"));
        comboTipo = new JComboBox<>(new String[]{"Tambor (Triplay/MDF)", "Tablero (Sólida)"});
        gridInput.add(comboTipo);

        gridInput.add(new JLabel("Grosor Triplay:"));
        comboGrosor = new JComboBox<>(new String[]{"3 mm", "6 mm", "9 mm", "12 mm"});
        gridInput.add(comboGrosor);

        gridInput.add(new JLabel("Ancho (m):"));
        txtAncho = new JTextField("0.90");
        gridInput.add(txtAncho);

        gridInput.add(new JLabel("Alto (m):"));
        txtAlto = new JTextField("2.10");
        gridInput.add(txtAlto);

        gridInput.add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField("1");
        gridInput.add(txtCantidad);

        JButton btnCalc = new JButton("Calcular Presupuesto Técnico");
        btnCalc.addActionListener(e -> calcular());
        
        lblResultado = new JLabel("<html><body style='width: 400px;'>Configure precios y luego calcule.</body></html>");
        
        pCotizador.add(gridInput, BorderLayout.NORTH);
        pCotizador.add(new JScrollPane(lblResultado), BorderLayout.CENTER);
        pCotizador.add(btnCalc, BorderLayout.SOUTH);

        // --- PESTAÑA 2: CONFIGURACIÓN DE MATERIALES ---
        JPanel pPrecios = new JPanel(new BorderLayout(10, 10));
        pPrecios.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JPanel gridPrecios = new JPanel(new GridLayout(10, 2, 5, 5));
        gridPrecios.add(new JLabel("Marco (ML):")); fMarco = new JTextField(String.valueOf(cMarcoML)); gridPrecios.add(fMarco);
        gridPrecios.add(new JLabel("Batiente (ML):")); fBatiente = new JTextField(String.valueOf(cBatienteML)); gridPrecios.add(fBatiente);
        gridPrecios.add(new JLabel("Chambrana (ML):")); fChambrana = new JTextField(String.valueOf(cChambranaML)); gridPrecios.add(fChambrana);
        gridPrecios.add(new JLabel("Tabla Bastidor (Pza):")); fBastidor = new JTextField(String.valueOf(cTablaBastidor)); gridPrecios.add(fBastidor);
        gridPrecios.add(new JLabel("Madera Tablero (M2):")); fTablero = new JTextField(String.valueOf(cTableroM2)); gridPrecios.add(fTablero);
        gridPrecios.add(new JLabel("Triplay 3mm (Hoja):")); f3mm = new JTextField(String.valueOf(cTriplay3mm)); gridPrecios.add(f3mm);
        gridPrecios.add(new JLabel("Triplay 6mm (Hoja):")); f6mm = new JTextField(String.valueOf(cTriplay6mm)); gridPrecios.add(f6mm);
        gridPrecios.add(new JLabel("Triplay 9mm (Hoja):")); f9mm = new JTextField(String.valueOf(cTriplay9mm)); gridPrecios.add(f9mm);
        gridPrecios.add(new JLabel("Triplay 12mm (Hoja):")); f12mm = new JTextField(String.valueOf(cTriplay12mm)); gridPrecios.add(f12mm);

        JButton btnSave = new JButton("Guardar Nuevos Precios");
        btnSave.addActionListener(e -> guardarPrecios());
        
        pPrecios.add(new JLabel("Actualice costos de maderería:"), BorderLayout.NORTH);
        pPrecios.add(new JScrollPane(gridPrecios), BorderLayout.CENTER);
        pPrecios.add(btnSave, BorderLayout.SOUTH);

        tabs.addTab("Cotizador", pCotizador);
        tabs.addTab("Precios de Material", pPrecios);
        add(tabs);
    }

    private void guardarPrecios() {
        try {
            cMarcoML = Double.parseDouble(fMarco.getText());
            cBatienteML = Double.parseDouble(fBatiente.getText());
            cChambranaML = Double.parseDouble(fChambrana.getText());
            cTablaBastidor = Double.parseDouble(fBastidor.getText());
            cTableroM2 = Double.parseDouble(fTablero.getText());
            cTriplay3mm = Double.parseDouble(f3mm.getText());
            cTriplay6mm = Double.parseDouble(f6mm.getText());
            cTriplay9mm = Double.parseDouble(f9mm.getText());
            cTriplay12mm = Double.parseDouble(f12mm.getText());
            JOptionPane.showMessageDialog(this, "Precios actualizados.");
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error en precios."); }
    }

    private void calcular() {
        try {
            double ancho = Double.parseDouble(txtAncho.getText());
            double alto = Double.parseDouble(txtAlto.getText());
            int cant = Integer.parseInt(txtCantidad.getText());

            double ml = (alto * 2) + ancho;
            double costoEstructura = (ml * cMarcoML) + (ml * cBatienteML) + (ml * 2 * cChambranaML);
            
            double costoHoja = 0;
            String detalle = "";

            if (comboTipo.getSelectedIndex() == 0) { // TAMBOR
                double pHoja = switch(comboGrosor.getSelectedIndex()) {
                    case 0 -> cTriplay3mm; case 1 -> cTriplay6mm;
                    case 2 -> cTriplay9mm; default -> cTriplay12mm;
                };
                costoHoja = (pHoja * 2) + cTablaBastidor;
                detalle = "<b>Puerta de Tambor:</b><br>- 2 Hojas de Triplay: $" + (pHoja * 2) + 
                          "<br>- 1 Tabla para Bastidor: $" + cTablaBastidor;
            } else { // TABLERO
                costoHoja = (ancho * alto) * cTableroM2;
                detalle = "<b>Puerta de Tablero:</b><br>- Madera Sólida: $" + String.format("%.2f", costoHoja);
            }

            double totalU = costoEstructura + costoHoja;
            lblResultado.setText(String.format(
                "<html><div style='padding:5px;'>%s<br><br><b>Instalación:</b><br>- Marcos/Chambranas: $%.2f<br>" +
                "<hr><h2 style='color:green;'>Total (%d pzas): $%.2f MXN</h2></div></html>",
                detalle, costoEstructura, cant, totalU * cant
            ));
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Revisa las medidas."); }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        SwingUtilities.invokeLater(() -> new carpinteria().setVisible(true));
    }
}