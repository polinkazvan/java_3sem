package org.example.view;

import org.example.service.Statistics;

import javax.swing.*;
import java.awt.*;

public class StatsDialog extends JDialog {
    public StatsDialog(JFrame owner, Statistics stats) {
        super(owner, "Статистика", true);

        JPanel grid = new JPanel(new GridLayout(0, 2, 20, 8));
        addRow(grid, "Всего записей:", String.valueOf(stats.total()));
        addRow(grid, "Просмотрено:", String.valueOf(stats.watched()));
        addRow(grid, "В планах:", String.valueOf(stats.planned()));
        addRow(grid, "Время просмотра:", formatTime(stats.watchedMinutes()));
        addRow(grid, "Средняя оценка:", formatRating(stats.averageRating()));
        addRow(grid, "Любимый жанр:",
                stats.favoriteGenre() != null ? stats.favoriteGenre().toString() : "—");

        JButton closeButton = new JButton("Закрыть");
        closeButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(closeButton);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(16, 16, 12, 16));
        content.add(grid, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        setContentPane(content);

        getRootPane().setDefaultButton(closeButton);
        pack();
        setLocationRelativeTo(owner);
    }

    private void addRow(JPanel panel, String name, String value) {
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(valueLabel.getFont().deriveFont(Font.BOLD));
        panel.add(new JLabel(name));
        panel.add(valueLabel);
    }

    private String formatTime(int minutes) {
        int hours = minutes / 60;
        int rest = minutes % 60;
        return hours + " ч " + rest + " мин";
    }

    private String formatRating(Double rating) {
        if (rating == null) {
            return "—";
        }
        return String.format("%.1f", rating);
    }
}