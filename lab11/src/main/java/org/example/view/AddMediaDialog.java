package org.example.view;

import org.example.model.Genre;
import org.example.model.ValidationException;
import org.example.service.MediaService;
import org.example.storage.StorageException;

import javax.swing.*;
import java.awt.*;

public class AddMediaDialog extends JDialog {
    private final MediaService service;
    private final JRadioButton movieButton = new JRadioButton("Фильм", true);
    private final JTextField titleField = new JTextField(20);
    private final JTextField yearField = new JTextField();
    private final JComboBox<Genre> genreBox = new JComboBox<>(Genre.values());
    private final JTextField durationField = new JTextField();
    private final JTextField seasonsField = new JTextField();
    private final JTextField episodesField = new JTextField();
    private final JTextField minutesField = new JTextField();

    private boolean added = false;

    public AddMediaDialog(JFrame owner, MediaService service) {
        super(owner, "Добавить фильм или сериал", true);
        this.service = service;

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(movieButton);
        JRadioButton seriesButton = new JRadioButton("Сериал");
        typeGroup.add(seriesButton);
        movieButton.addActionListener(e -> updateFields());
        seriesButton.addActionListener(e -> updateFields());

        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        typePanel.add(movieButton);
        typePanel.add(seriesButton);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Тип:"));
        form.add(typePanel);
        form.add(new JLabel("Название:"));
        form.add(titleField);
        form.add(new JLabel("Год:"));
        form.add(yearField);
        form.add(new JLabel("Жанр:"));
        form.add(genreBox);
        form.add(new JLabel("Длительность, мин:"));
        form.add(durationField);
        form.add(new JLabel("Сезонов:"));
        form.add(seasonsField);
        form.add(new JLabel("Серий всего:"));
        form.add(episodesField);
        form.add(new JLabel("Минут в серии:"));
        form.add(minutesField);

        JButton saveButton = new JButton("Сохранить");
        JButton cancelButton = new JButton("Отмена");
        saveButton.addActionListener(e -> save());
        cancelButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancelButton);
        buttons.add(saveButton);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(form, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        setContentPane(content);

        getRootPane().setDefaultButton(saveButton);
        updateFields();
        pack();
        setLocationRelativeTo(owner);
    }

    public boolean isAdded() {
        return added;
    }

    private void updateFields() {
        boolean isMovie = movieButton.isSelected();
        durationField.setEnabled(isMovie);
        seasonsField.setEnabled(!isMovie);
        episodesField.setEnabled(!isMovie);
        minutesField.setEnabled(!isMovie);
    }

    private void save() {
        try {
            Genre genre = (Genre) genreBox.getSelectedItem();
            if (movieButton.isSelected()) {
                service.addMovie(titleField.getText(), yearField.getText(), genre,
                        durationField.getText());
            } else {
                service.addSeries(titleField.getText(), yearField.getText(), genre,
                        seasonsField.getText(), episodesField.getText(), minutesField.getText());
            }
            added = true;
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