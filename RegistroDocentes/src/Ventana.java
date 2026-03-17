import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Ventana extends JFrame {

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtMateria;

    private JButton btnGuardar;

    public Ventana() {
        setTitle("Registro Docente");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        inicializarComponentes();
    }

    private void inicializarComponentes() {

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 50, 100, 30);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 50, 200, 30);
        add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(50, 100, 100, 30);
        add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(150, 100, 200, 30);
        add(txtApellido);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(50, 150, 100, 30);
        add(lblMateria);

        txtMateria = new JTextField();
        txtMateria.setBounds(150, 150, 200, 30);
        add(txtMateria);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(150, 200, 100, 30);
        add(btnGuardar);

        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
    }

    private void btnGuardarActionPerformed(ActionEvent evt) {

        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String materia = txtMateria.getText();

        Docente docente = new Docente();
        docente.setNombre(nombre);
        docente.setApellido(apellido);
        docente.setMateria(materia);

        JOptionPane.showMessageDialog(null,
                "Guardado:\n" +
                        docente.getNombre() + " " +
                        docente.getApellido() + "\n" +
                        docente.getMateria()
        );
    }
}