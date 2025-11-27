package boje;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JColorChooser;
import javax.swing.SwingConstants;
import java.awt.Font;

public class Boje {

	private JFrame frame;
	private Color aktivnaBojaIvica = Color.BLACK;
	private Color aktivnaBojaPopuna = Color.WHITE;

	private JLabel lblIvica;
	private JLabel lblPopuna;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Boje window = new Boje();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Boje() {
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 500, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

	
		lblIvica = new JLabel("Border color");
		lblIvica.setOpaque(true);
		lblIvica.setBackground(new Color(128, 128, 255));
		lblIvica.setHorizontalAlignment(SwingConstants.CENTER);
		lblIvica.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblIvica.setBounds(50, 90, 170, 60);
		frame.getContentPane().add(lblIvica);

	
		lblPopuna = new JLabel("Inner color");
		lblPopuna.setOpaque(true);
		lblPopuna.setBackground(new Color(128, 128, 128));
		lblPopuna.setHorizontalAlignment(SwingConstants.CENTER);
		lblPopuna.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblPopuna.setBounds(260, 90, 170, 60);
		frame.getContentPane().add(lblPopuna);

	
		lblIvica.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Color novaBoja = JColorChooser.showDialog(frame, "Izaberite boju ivice", aktivnaBojaIvica);
				if (novaBoja != null) {
					aktivnaBojaIvica = novaBoja;
					lblIvica.setBackground(novaBoja);
				}
			}
		});

		
		lblPopuna.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Color novaBoja = JColorChooser.showDialog(frame, "Izaberite boju popune", aktivnaBojaPopuna);
				if (novaBoja != null) {
					aktivnaBojaPopuna = novaBoja;
					lblPopuna.setBackground(novaBoja);
				}
			}
		});
	}
}
