package igu;

import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.JTextComponent;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CargaDatos extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public CargaDatos() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 930, 579);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel Formulario = new JPanel();
		Formulario.setBounds(251, 98, 394, 399);
		contentPane.add(Formulario);
		Formulario.setLayout(null);
		
		JButton btnNewButton = new JButton("CREAR CLIENTE");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CargarClientes	pantalla = new CargarClientes();
				pantalla.setVisible(true);
				pantalla.setLocationRelativeTo(null);
			}
		});
		btnNewButton.setBounds(43, 33, 302, 40);
		Formulario.add(btnNewButton);
		
		JButton btnCrearServicio = new JButton("CREAR SERVICIO");
		btnCrearServicio.setBounds(43, 97, 302, 40);
		Formulario.add(btnCrearServicio);
		
		JButton btnNewButton_1_1 = new JButton("CREAR TRABAJO");
		btnNewButton_1_1.setBounds(43, 160, 302, 40);
		Formulario.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("VOLVER");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_1_1_1.setBounds(43, 296, 302, 40);
		Formulario.add(btnNewButton_1_1_1);
		
		JLabel lblCargaDeDatos = new JLabel("CARGA DE DATOS");
		lblCargaDeDatos.setBounds(302, 11, 511, 43);
		lblCargaDeDatos.setFont(new Font("Arial Black", Font.PLAIN, 30));
		contentPane.add(lblCargaDeDatos);

	}
	
}
