package igu;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class Principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	
	
	public Principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 755, 488);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(109, 91, 521, 298);
		contentPane.add(panel_1);
		
		JButton btnCargarDatos = new JButton("Cargar Datos");
		btnCargarDatos.setBounds(135, 29, 235, 31);
		btnCargarDatos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		CargaDatos	pantalla = new CargaDatos();
		pantalla.setVisible(true);
		pantalla.setLocationRelativeTo(null);
		
			}
		});
		
		JButton btnNewButton = new JButton("Ver Datos");
		btnNewButton.setBounds(135, 83, 235, 31);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		panel_1.setLayout(null);
		panel_1.add(btnNewButton);
		panel_1.add(btnCargarDatos);
		
		JButton btnSalirX = new JButton("salir x");
		btnSalirX.setBounds(135, 135, 235, 31);
		panel_1.add(btnSalirX);
		
		JPanel panel = new JPanel();
		panel.setBounds(109, 10, 521, 53);
		contentPane.add(panel);
		
		JLabel lblNewLabel = new JLabel("ADMINISTRACION TELEFONOS");
		lblNewLabel.setFont(new Font("Arial Black", Font.PLAIN, 30));
		panel.add(lblNewLabel);

	}
}
