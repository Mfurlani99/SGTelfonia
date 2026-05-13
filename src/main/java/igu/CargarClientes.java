package igu;

import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.JTextComponent;

import logic.Controlador;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CargarClientes extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtTelefono;
	private JTextField txtMail;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CargarClientes frame = new CargarClientes();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CargarClientes() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 926, 575);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 900, 525);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Cargar Clientes");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 30));
		lblNewLabel.setBounds(168, 11, 535, 55);
		panel.add(lblNewLabel);
		
		JPanel Form = new JPanel();
		Form.setBounds(203, 77, 441, 201);
		panel.add(Form);
		Form.setLayout(null);
		
		JLabel Nombre = new JLabel("Nombre :");
		Nombre.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Nombre.setBounds(10, 29, 77, 27);
		Form.add(Nombre);
		
		JLabel Apellido = new JLabel("Apellido :");
		Apellido.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Apellido.setBounds(10, 67, 77, 27);
		Form.add(Apellido);
		
		JLabel Telefono = new JLabel("Telefono :");
		Telefono.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Telefono.setBounds(10, 105, 77, 27);
		Form.add(Telefono);
		
		JLabel Mail = new JLabel("Mail :");
		Mail.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Mail.setBounds(10, 143, 77, 27);
		Form.add(Mail);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(73, 34, 289, 20);
		Form.add(txtNombre);
		txtNombre.setColumns(10);
		
		txtApellido = new JTextField();
		txtApellido.setColumns(10);
		txtApellido.setBounds(73, 72, 289, 20);
		Form.add(txtApellido);
		
		txtTelefono = new JTextField();
		txtTelefono.setColumns(10);
		txtTelefono.setBounds(73, 110, 289, 20);
		Form.add(txtTelefono);
		
		txtMail = new JTextField();
		txtMail.setColumns(10);
		txtMail.setBounds(43, 148, 289, 20);
		Form.add(txtMail);
		
		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			limpiarCampos(Form);
			
				
			}
		});
		btnLimpiar.setBounds(203, 302, 141, 68);
		panel.add(btnLimpiar);
		
		Controlador control = new Controlador();
		
		
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			String nombreC = txtNombre.getText();
			String apellidoC= txtApellido.getText();
			String telefonoC = txtTelefono.getText();
			String mailC = txtMail.getText();
				
			control.guardarcli(nombreC,apellidoC,telefonoC,mailC);	
			
			
			}
		});
		btnGuardar.setBounds(503, 302, 141, 68);
		panel.add(btnGuardar);

	}
	public void limpiarCampos(Container container) {
	    for (Component c : container.getComponents()) {
	        
	        if (c instanceof JTextComponent) {
	            ((JTextComponent) c).setText("");
	        } 
	        else if (c instanceof Container) {
	            limpiarCampos((Container) c); 
	        }
	    }
	}
}
