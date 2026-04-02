package Controlador;
import Modelo.Usuario;
import Modelo.Compra;
import Modelo.UsuarioDAO;
import Vista.VentanaCompra;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class CompraControlador implements ActionListener {

    private VentanaCompra vista;
    private UsuarioDAO    dao;

    // El controlador recibe la vista y crea el DAO
    public CompraControlador(VentanaCompra vista) {
        this.vista = vista;
        this.dao = new UsuarioDAO();

        // Registrar este controlador como oyente de los 3 botones
        vista.btnComprar.addActionListener(this);
        vista.btnMostrarDatos.addActionListener(this);
        vista.btnLimpiar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();

        if (fuente == vista.btnComprar) {
            realizarCompra();
        } else if (fuente == vista.btnMostrarDatos) {
            mostrarDatosUsuario();
        } else if (fuente == vista.btnLimpiar) {
            limpiar();
        }
    }

    // ─────────────────────────────────────────────────────────────
    //  BOTÓN 1: Realizar Compra
    // ─────────────────────────────────────────────────────────────
    private void realizarCompra() {
        // Leer datos de la Vista
        String nombre   = vista.txtNombre.getText().trim();
        String apellido = vista.txtApellido.getText().trim();
        String tipo     = vista.txtTipo.getText().trim().toUpperCase();
        String producto = vista.txtProducto.getText().trim();

        // Validar que los campos no estén vacíos
        if (nombre.isEmpty() || apellido.isEmpty() ||
            vista.txtEdad.getText().isEmpty() ||
            vista.txtValorUnitario.getText().isEmpty() ||
            vista.txtCantidad.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                "Por favor complete todos los campos obligatorios.",
                "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int    edad          = Integer.parseInt(vista.txtEdad.getText().trim());
        String telefono      = vista.txtTelefono.getText().trim();
        double valorUnitario = Double.parseDouble(vista.txtValorUnitario.getText().trim());
        int    cantidad      = Integer.parseInt(vista.txtCantidad.getText().trim());

        // Calcular descuento según tipo
        double porcentajeDescuento = 0;
        String textoDescuento;
        if (tipo.equals("A"))      { porcentajeDescuento = 0.40; textoDescuento = "40%"; }
        else if (tipo.equals("B")) { porcentajeDescuento = 0.20; textoDescuento = "20%"; }
        else if (tipo.equals("C")) { porcentajeDescuento = 0.10; textoDescuento = "10%"; }
        else                       { textoDescuento = "No se le realiza descuento"; }

        double totalBruto  = valorUnitario * cantidad;
        double montoDesc   = totalBruto * porcentajeDescuento;
        double totalPagar  = totalBruto - montoDesc;

        // Crear objetos Modelo
        Usuario usuario = new Usuario(nombre, apellido, edad, telefono,
                                      tipo.isEmpty() ? null : tipo);
        Compra  compra  = new Compra(producto, valorUnitario, cantidad,
                                     porcentajeDescuento, totalPagar);

        // Guardar en BD
        int idUsuario = dao.guardarUsuario(usuario);
        if (idUsuario != -1) {
            dao.guardarCompra(idUsuario, compra);
        }

        // Actualizar etiquetas de la Vista
        vista.lblNombreResult.setText("Cliente: " + nombre + " " + apellido);
        vista.lblTipoResult.setText("Tipo: " + (tipo.isEmpty() ? "Sin tipo" : tipo));
        vista.lblPrecioTotal.setText("Precio total bruto: $" + String.format("%.2f", totalBruto));
        vista.lblDescuento.setText("Descuento: " + textoDescuento);
        vista.lblPrecioReal.setText("Precio real a pagar: $" + String.format("%.2f", totalPagar));
    }

    // ─────────────────────────────────────────────────────────────
    //  BOTÓN 2: Mostrar Datos del Usuario
    // ─────────────────────────────────────────────────────────────
    private void mostrarDatosUsuario() {
        String nombre   = vista.txtNombre.getText().trim();
        String apellido = vista.txtApellido.getText().trim();
        String edad     = vista.txtEdad.getText().trim();
        String telefono = vista.txtTelefono.getText().trim();
        String tipo     = vista.txtTipo.getText().trim();

        // Si todos están vacíos, mostrar advertencia
        if (nombre.isEmpty() && apellido.isEmpty() && edad.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                "Los campos se encuentran vacíos.",
                "Sin datos", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Mostrar en etiquetas
        vista.lblNombreResult.setText("Nombre: "   + nombre + " " + apellido);
        vista.lblTipoResult.setText("Edad: "       + edad);
        vista.lblPrecioTotal.setText("Teléfono: "  + telefono);
        vista.lblDescuento.setText("Tipo: "        + (tipo.isEmpty() ? "Sin tipo" : tipo));
        vista.lblPrecioReal.setText("");
    }

    // ─────────────────────────────────────────────────────────────
    //  BOTÓN 3: Limpiar
    // ─────────────────────────────────────────────────────────────
    private void limpiar() {
        // Limpiar campos de texto
        vista.txtNombre.setText("");
        vista.txtApellido.setText("");
        vista.txtEdad.setText("");
        vista.txtTelefono.setText("");
        vista.txtTipo.setText("");
        vista.txtProducto.setText("");
        vista.txtValorUnitario.setText("");
        vista.txtCantidad.setText("");

        // Limpiar etiquetas de resultados
        vista.lblNombreResult.setText("");
        vista.lblTipoResult.setText("");
        vista.lblPrecioTotal.setText("");
        vista.lblDescuento.setText("");
        vista.lblPrecioReal.setText("");
    }
}


