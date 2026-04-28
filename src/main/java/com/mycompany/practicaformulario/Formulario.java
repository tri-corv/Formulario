package com.mycompany.practicaformulario;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Formulario extends JFrame {

    JTextField txtNombre, txtApellido, txtDni, txtPasaporte, txtTelefono, txtCodigoPostal, txtDomicilio;

    public Formulario() {
        setTitle("Carga de contacto");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(9, 2, 10, 10));

        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        // Campos
        add(new JLabel("Nombre: "));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Apellido: "));
        txtApellido = new JTextField();
        add(txtApellido);

        add(new JLabel("N° DNI: "));
        txtDni = new JTextField();
        add(txtDni);

        add(new JLabel("N° Pasaporte: "));
        txtPasaporte = new JTextField();
        add(txtPasaporte);

        add(new JLabel("N° Teléfono: "));
        txtTelefono = new JTextField();
        add(txtTelefono);

        add(new JLabel("Código Postal: "));
        txtCodigoPostal = new JTextField();
        add(txtCodigoPostal);

        add(new JLabel("Domicilio: "));
        txtDomicilio = new JTextField();
        add(txtDomicilio);

        // Botones
        JButton validar = new JButton("VALIDAR");
        JButton limpiar = new JButton("LIMPIAR");
        JButton cerrar = new JButton("CERRAR");

        add(validar);
        add(limpiar);
        add(cerrar);

        // Eventos
        validar.addActionListener(e -> validarFormulario());
        limpiar.addActionListener(e -> limpiarFormulario());
        cerrar.addActionListener(e -> System.exit(0));
    }

    private void validarFormulario() {
        if (!txtNombre.getText().matches("[a-zA-Z]+")) {
            mostrarError("Nombre inválido.");
            return;
        }

        if (!txtApellido.getText().matches("[a-zA-Z]+")) {
            mostrarError("Apellido inválido.");
            return;
        }

        //DNI o Pasaporte (solo uno)
        if (!txtDni.getText().isEmpty() && !txtPasaporte.getText().isEmpty()) {
            mostrarError(("Solo puede completar DNI o Pasaporte"));
            return;
        }

        if (txtDni.getText().isEmpty() && txtPasaporte.getText().isEmpty()) {
            mostrarError("Debe completar DNI o Pasaporte");
            return;
        }

        // DNI válido
        if (!txtDni.getText().isEmpty()) {
            if (!txtDni.getText().matches("\\d{8}")) {
                mostrarError("DNI debe tener 8 números.");
                return;
            }
        }

        // Pasaporte válido
        if (!txtPasaporte.getText().isEmpty()) {
            if (!txtPasaporte.getText().matches("[A-Z]\\d{8}")) {
                mostrarError("Pasaporte inválido (Ej: A12345678)");
                return;
            }
        }

        // Telefono válido
        String telefono = txtTelefono.getText();

        if (!telefono.matches("[0-9+()\\- ]+")) {
            mostrarError("Teléfono contiene caracteres inválidos");
            return;
        }

        String soloNumeros = telefono.replaceAll("\\D", "");

        if (soloNumeros.length() < 6) {
            mostrarError("El teléfono debe tener al menos 6 dígitos.");
            return;
        }

        // Código postal
        String cp = txtCodigoPostal.getText();

        if (!cp.matches("\\d{4}")) {
            mostrarError("El código postal debe tener exactamente 4 dígitos.");
            return;
        }

        // Válida dirección
        if (txtDomicilio.getText().isEmpty()) {
            mostrarError("Ingrese una dirección válida.");
            return;
        }

        JOptionPane.showMessageDialog(this, "Formulario válido.");
    }

    public void limpiarFormulario() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtDni.setText("");
        txtPasaporte.setText("");
        txtTelefono.setText("");
        txtCodigoPostal.setText("");
        txtDomicilio.setText("");
    }

    public void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        new Formulario().setVisible(true);
    }
}
