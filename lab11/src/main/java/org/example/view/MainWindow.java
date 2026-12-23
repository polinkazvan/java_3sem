package org.example.view;

import org.example.model.Media;
import org.example.service.*;
import org.example.storage.StorageException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private static final String[] COLUMNS =
            {"Тип", "Название", "Год", "Жанр", "Длительность", "Оценка", "Статус"};

    private final MediaService service;

    private final JComboBox<SortStrategy> sortBox = new JComboBox<>(new SortStrategy[]{
            new SortByRating(), new SortByTitle(), new SortByYear()
    });

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable table = new JTable(tableModel);
    private final JTextArea reviewArea = new JTextArea(3, 0);
    private List<Media> currentItems = List.of();

    public MainWindow(MediaService service) {
        super("Дневник кинокритика");
        this.service = service;

        sortBox.addActionListener(e -> refreshTable());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Сортировка:"));
        top.add(sortBox);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);
        table.getColumnModel().getColumn(1).setPreferredWidth(250);
        table.getSelectionModel().addListSelectionListener(e -> showReview());

        reviewArea.setEditable(false);
        reviewArea.setLineWrap(true);
        reviewArea.setWrapStyleWord(true);
        JScrollPane reviewScroll = new JScrollPane(reviewArea);
        reviewScroll.setBorder(BorderFactory.createTitledBorder("Отзыв"));

        JButton addButton = new JButton("Добавить");
        JButton deleteButton = new JButton("Удалить");
        JButton rateButton = new JButton("Оценить");
        JButton statsButton = new JButton("Статистика");
        addButton.addActionListener(e -> addMedia());
        deleteButton.addActionListener(e -> deleteMedia());
        rateButton.addActionListener(e -> rateMedia());
        statsButton.addActionListener(e -> showStats());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(addButton);
        buttons.add(deleteButton);
        buttons.add(rateButton);
        buttons.add(statsButton);

        JPanel bottom = new JPanel(new BorderLayout(0, 8));
        bottom.add(reviewScroll, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);

        JPanel content = new JPanel(new BorderLayout(0, 8));
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        content.add(top, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(bottom, BorderLayout.SOUTH);
        setContentPane(content);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 550);
        setLocationRelativeTo(null);

        refreshTable();
    }

    private void refreshTable() {
        try {
            SortStrategy strategy = (SortStrategy) sortBox.getSelectedItem();
            currentItems = service.getAll(strategy);
        } catch (StorageException e) {
            showError(e.getMessage());
            currentItems = List.of();
        }

        tableModel.setRowCount(0);
        for (Media m : currentItems) {
            tableModel.addRow(new Object[]{
                    m.getTypeName(),
                    m.getTitle(),
                    m.getYear(),
                    m.getGenre(),
                    m.getDetails(),
                    m.getRating() != null ? m.getRating() : "—",
                    m.isWatched() ? "Просмотрено" : "В планах"
            });
        }
        reviewArea.setText("");
    }

    private void showReview() {
        int row = table.getSelectedRow();
        if (row == -1 || row >= currentItems.size()) {
            reviewArea.setText("");
            return;
        }
        Media m = currentItems.get(row);
        if (m.getReview() != null) {
            reviewArea.setText(m.getReview());
        } else if (m.isWatched()) {
            reviewArea.setText("Отзыв не написан");
        } else {
            reviewArea.setText("Ещё не просмотрено");
        }
        reviewArea.setCaretPosition(0);
    }

    private Media getSelectedMedia() {
        int row = table.getSelectedRow();
        if (row == -1 || row >= currentItems.size()) {
            JOptionPane.showMessageDialog(this, "Сначала выберите запись в таблице",
                    "Ничего не выбрано", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }
        return currentItems.get(row);
    }

    private void addMedia() {
        AddMediaDialog dialog = new AddMediaDialog(this, service);
        dialog.setVisible(true);
        if (dialog.isAdded()) {
            refreshTable();
        }
    }

    private void deleteMedia() {
        Media media = getSelectedMedia();
        if (media == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Удалить «" + media.getTitle() + "»?",
                "Удаление", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            service.delete(media);
            refreshTable();
        } catch (StorageException e) {
            showError(e.getMessage());
        }
    }

    private void rateMedia() {
        Media media = getSelectedMedia();
        if (media == null) {
            return;
        }
        ReviewDialog dialog = new ReviewDialog(this, service, media);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            refreshTable();
        }
    }

    private void showStats() {
        try {
            new StatsDialog(this, service.getStatistics()).setVisible(true);
        } catch (StorageException e) {
            showError(e.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}