package contable;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(Main::mostrar);
  }

  public static void mostrar() {
    JFrame ventana = new JFrame("Aplicacion de Facturacion Contable");
    ventana.setDefaultCloseOperation(3);
    JPanel panel = new JPanel(new BorderLayout(12, 12));
    panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
    JPanel datos = new JPanel(new GridLayout(3, 2, 8, 8));
    JTextField producto = new JTextField("Monitor");
    JTextField precio = new JTextField("125.00");
    JTextField cantidad = new JTextField("4");
    datos.add(new JLabel("Producto"));
    datos.add(producto);
    datos.add(new JLabel("Precio unitario ($)"));
    datos.add(precio);
    datos.add(new JLabel("Cantidad"));
    datos.add(cantidad);
    JTextArea resultado = new JTextArea(7, 30);
    resultado.setEditable(false);
    resultado.setFont(new Font("Monospaced", 0, 14));
    JButton calcular = new JButton("Calcular factura");
    JButton limpiar = new JButton("Limpiar");
    JButton salir = new JButton("Salir");
    calcular.addActionListener(evento -> {
          try {
            if (producto.getText().trim().isEmpty())
              throw new IllegalArgumentException("Ingrese el producto.");
            Factura factura = (new Calculadora()).calcular(new BigDecimal(precio.getText().trim().replace(',', '.')), Integer.parseInt(cantidad.getText().trim()));
            resultado.setText("Subtotal:       $" + factura.subtotal + "\nDescuento:      $" + factura.descuento + "\nBase imponible: $" + factura.baseImponible + "\nIVA (15%):      $" + factura.iva + "\nTotal:          $" + factura.total);
          } catch (IllegalArgumentException illegalArgumentException) {
            resultado.setText("");
            JOptionPane.showMessageDialog(ventana, "Verifique los datos ingresados.", "Error", 0);
          }
        });
    limpiar.addActionListener(evento -> {
          producto.setText("");
          precio.setText("");
          cantidad.setText("");
          resultado.setText("");
        });
    salir.addActionListener(evento -> ventana.dispose());
    JPanel botones = new JPanel();
    botones.add(calcular);
    botones.add(limpiar);
    botones.add(salir);
    panel.add(datos, "North");
    panel.add(new JScrollPane(resultado), "Center");
    panel.add(botones, "South");
    ventana.setContentPane(panel);
    ventana.pack();
    ventana.setLocationRelativeTo(null);
    ventana.setVisible(true);
  }
}
