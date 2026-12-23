package org.example.view;

import org.example.model.Media;
import org.example.model.ValidationException;
import org.example.service.MediaService;
import org.example.storage.StorageException;

import javax.swing.*;
import java.awt.*;

public class ReviewDialog extends JDialog {
    private final MediaService service;
    private final Media media;
    private final JSpinner ratingSpinner;
    private final JTextArea reviewArea = new JTextArea(6, 30);
    private boolean saved = false;

    public ReviewDialog(JFrame owner, MediaService service, Media media) {
        super(owner, "Оценка: " + media.getTitle(), true);
        this.service = service;
        this.media = media;

        int startRating = media.getRating() != null ? media.getRating() : 5;
        ratingSpinner = new JSpinner(new SpinnerNumberModel(startRating, 1, 10, 1));

        reviewArea.setLineWrap(true);
        reviewArea.setWrapStyleWord(true);
        if (media.getReview() != null) {
            reviewArea.setText(media.getReview());
        }

        JPanel ratingPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        ratingPanel.add(new JLabel("Оценка (1–10):  "));
        ratingPanel.add(ratingSpinner);

        JPanel reviewPanel = new JPanel(new BorderLayout(0, 5));
        reviewPanel.add(new JLabel("Отзыв:"), BorderLayout.NORTH);
        reviewPanel.add(new JScrollPane(reviewArea), BorderLayout.CENTER);

        JButton saveButton = new JButton("Сохранить");
        JButton cancelButton = new JButton("Отмена");
        saveButton.addActionListener(e -> save());
        cancelButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancelButton);
        buttons.add(saveButton);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(ratingPanel, BorderLayout.NORTH);
        content.add(reviewPanel, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        setContentPane(content);

        pack();
        setLocationRelativeTo(owner);
    }

    public boolean isSaved() {
        return saved;
    }

    private void save() {
        try {
            int rating = (Integer) ratingSpinner.getValue();
            service.rate(media, rating, reviewArea.getText());
            saved = true;
            dispose();
        } catch (ValidationException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Проверьте данные", JOptionPane.WARNING_MESSAGE);
        } catch (StorageException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}