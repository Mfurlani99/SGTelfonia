package igu;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.ControladorPersistencia;
import logic.Cliente;
import logic.Servicio;

import javax.swing.JLabel;
import java.awt.Font;


import javax.swing.SwingConstants;
import javax.swing.JComboBox;
import java.awt.TextField;
import java.util.List;

import javax.swing.JButton;

public class CargaTrabajo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private ControladorPersistencia controlador;
	private JComboBox<Cliente> comboClientes;
	private JComboBox<Servicio> comboServicio;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CargaTrabajo frame = new CargaTrabajo();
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
	public CargaTrabajo() {
		 controlador = new ControladorPersistencia();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 923, 574);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(246, 94, 376, 350);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("cliente");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1.setBounds(10, 28, 57, 28);
		panel.add(lblNewLabel_1);
		
		comboClientes = new JComboBox<>();
		comboClientes.setBounds(65, 28, 182, 27);
		panel.add(comboClientes);
		
		
		JLabel lblNewLabel_1_1 = new JLabel("Servicio");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_1.setBounds(10, 82, 57, 28);
		panel.add(lblNewLabel_1_1);
		
	    comboServicio = new JComboBox<>();
		comboServicio.setBounds(72, 85, 175, 27);
		panel.add(comboServicio);
		
		TextField textField = new TextField();
		textField.setBounds(72, 136, 175, 28);
		panel.add(textField);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Fecha");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_1_1.setBounds(10, 136, 57, 28);
		panel.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Costo");
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_1_1_1.setBounds(10, 185, 57, 28);
		panel.add(lblNewLabel_1_1_1_1);
		
		TextField textField_1 = new TextField();
		textField_1.setBounds(72, 185, 175, 28);
		panel.add(textField_1);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel("Estado");
		lblNewLabel_1_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_1_1_1_1.setBounds(10, 234, 57, 28);
		panel.add(lblNewLabel_1_1_1_1_1);
		
		JComboBox comboBox_1_1 = new JComboBox();
		comboBox_1_1.setBounds(65, 235, 175, 27);
		panel.add(comboBox_1_1);
		
		JButton btnNewButton = new JButton("Guardar");
		btnNewButton.setBounds(231, 293, 96, 46);
		panel.add(btnNewButton);
		
		JLabel lblNewLabel = new JLabel("CARGAR TRABAJO");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel.setBounds(225, 35, 414, 47);
		contentPane.add(lblNewLabel);
		
		cargarClientes();
		cargarServicios();
	}

	private void cargarClientes() {

	    List<Cliente> clientes = controlador.obtenerClientes();

	    comboClientes.removeAllItems();

	    for (Cliente c : clientes) {
	        comboClientes.addItem(c);
	    }
	}
	private void cargarServicios() {

	    List<Servicio> servicio = controlador.obtenerServicios();

	    comboServicio.removeAllItems();

	    for (Servicio s : servicio) {
	    	comboServicio.addItem(s);
	    }
	}
}
