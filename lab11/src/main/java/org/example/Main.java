package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.service.MediaService;
import org.example.storage.MediaRepository;
import org.example.storage.SqliteMediaRepository;
import org.example.storage.StorageException;
import org.example.view.MainWindow;

import javax.swing.*;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);
    private static final String DB_FILE = "movies.db";

    public static void main(String[] args) {
        logger.info("Программа запущена");

        Thread.setDefaultUncaughtExceptionHandler((thread, e) -> {
            logger.error("Непредвиденная ошибка", e);
            JOptionPane.showMessageDialog(null,
                    "Произошла непредвиденная ошибка. Подробности в logs/app.log",
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        });

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                logger.warn("Не удалось включить системный стиль окон", e);
            }

            try {
                MediaRepository repository = new SqliteMediaRepository(DB_FILE);
                MediaService service = new MediaService(repository);
                new MainWindow(service).setVisible(true);
                logger.info("Главное окно открыто");
            } catch (StorageException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(),
                        "Ошибка запуска", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}