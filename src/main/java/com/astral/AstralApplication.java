package com.astral;

import javax.swing.SwingUtilities;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.astral.view.MainFrame;
import com.formdev.flatlaf.themes.FlatMacLightLaf;

@SpringBootApplication
public class AstralApplication {

	public static void main(String[] args) {
		System.setProperty("java.awt.headless", "false");

		ConfigurableApplicationContext ctx = SpringApplication.run(AstralApplication.class, args);

		SwingUtilities.invokeLater(() -> {
			FlatMacLightLaf.setup();
			new MainFrame(ctx).setVisible(true);
		});
	}

}
