import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmCaja extends JFrame {

    private LogicaCaja logica;

    private JComboBox<String> cmbDenominacion;
    private JTextField txtExistencia;
    private JTextField txtValor;
    private JTable tabla;
    private DefaultTableModel modelo;

    public FrmCaja() {

        logica = new LogicaCaja();

        setTitle("Sistema Caja Registradora");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        crearInterfaz();
    }

    private void crearInterfaz() {

        // PARTE SUPERIOR

        JPanel panelSuperior = new JPanel();
        panelSuperior.setBorder(BorderFactory.createTitledBorder("Registrar Existencias"));

        cmbDenominacion = new JComboBox<>();

        int[] denominaciones = logica.getDenominaciones();

        for (int i = 0; i < denominaciones.length; i++) {
            cmbDenominacion.addItem("$ " + denominaciones[i]);
        }

        txtExistencia = new JTextField(8);
        JButton btnRegistrar = new JButton("Registrar");

        panelSuperior.add(new JLabel("Denominación:"));
        panelSuperior.add(cmbDenominacion);
        panelSuperior.add(new JLabel("Cantidad:"));
        panelSuperior.add(txtExistencia);
        panelSuperior.add(btnRegistrar);

        add(panelSuperior, BorderLayout.NORTH);

        // PARTE CENTRAL

        JPanel panelCentro = new JPanel();
        panelCentro.setBorder(BorderFactory.createTitledBorder("Calcular Devuelta"));

        txtValor = new JTextField(10);
        JButton btnCalcular = new JButton("Calcular");

        panelCentro.add(new JLabel("Valor a devolver:"));
        panelCentro.add(txtValor);
        panelCentro.add(btnCalcular);

        add(panelCentro, BorderLayout.CENTER);

        // PARTE INFERIOR

        String[] columnas = {"Denominación", "Tipo", "Cantidad usada"};
        modelo = new DefaultTableModel(null, columnas);
        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado"));

        add(scroll, BorderLayout.SOUTH);

        // SITUACIONES

        btnRegistrar.addActionListener(e -> registrar());
        btnCalcular.addActionListener(e -> calcular());
    }

    // REGISTRAR EXISTENCIA

    private void registrar() {

        String texto = txtExistencia.getText();

        if (logica.esNumeroValido(texto)) {

            int cantidad = Integer.parseInt(texto);
            int indice = cmbDenominacion.getSelectedIndex();

            logica.registrarExistencia(indice, cantidad);
            System.out.println("Registrado: " + cantidad + " en indice " + indice);

            JOptionPane.showMessageDialog(this, "Existencia registrada correctamente.");
            txtExistencia.setText("");

        } else {
            JOptionPane.showMessageDialog(this, "Ingrese solo números positivos.");
        }
    }

    // CALCULAR DEVUELTA

    private void calcular() {

        modelo.setRowCount(0);

        String texto = txtValor.getText();

        if (!logica.esNumeroValido(texto)) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor válido.");
            return;
        }

        int valor = Integer.parseInt(texto);

        boolean resultado = logica.calcularDevuelta(valor);

        if (!resultado) {
            JOptionPane.showMessageDialog(this, "No hay forma exacta de devolver ese valor.");
            return;
        }

        int[] denominaciones = logica.getDenominaciones();
        String[] tipo = logica.getTipo();
        int[] usadas = logica.getUsadas();

        for (int i = 0; i < usadas.length; i++) {
            if (usadas[i] > 0) {
                modelo.addRow(new Object[]{
                        "$ " + denominaciones[i],
                        tipo[i],
                        usadas[i]
                });
            }
        }
    }
}