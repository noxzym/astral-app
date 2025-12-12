package com.astral_classic;

import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.astral_classic.view.MainFrame;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import com.formdev.flatlaf.ui.FlatRoundBorder;

@SpringBootApplication
public class AstralClassicApplication {

	public static void main(String[] args) {
		System.setProperty("java.awt.headless", "false");

		ConfigurableApplicationContext ctx = SpringApplication.run(AstralClassicApplication.class, args);

		SwingUtilities.invokeLater(() -> {
			FlatMacLightLaf.setup();
			customizeOptionPane();

			new MainFrame(ctx).setVisible(true);
		});
	}

	private static void customizeOptionPane() {
		// Border dengan padding untuk semua JOptionPane
		CompoundBorder border = BorderFactory.createCompoundBorder(
				new FlatRoundBorder(),
				new EmptyBorder(15, 15, 15, 15));

		UIManager.put("OptionPane.border", border);

		// Font styling
		UIManager.put("OptionPane.messageFont", UIManager.getFont("Label.font"));
		UIManager.put("OptionPane.buttonFont", UIManager.getFont("Button.font"));
	}
}
