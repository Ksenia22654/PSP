import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MultiSelectApp extends JFrame {
    private JList<String> list;
    private JTextField textField;
    private JButton selectButton;
    private JButton clearButton;
    
    public MultiSelectApp() {
        setTitle("Множественный выбор элементов");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String[] items = {
            "Яблоко", "Банан", "Апельсин", "Груша", "Виноград",
            "Клубника", "Арбуз", "Дыня", "Киви", "Манго"
        };
        
        list = new JList<>(items);
        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Выберите элементы:"));

        textField = new JTextField();
        textField.setEditable(false);
        textField.setBorder(BorderFactory.createTitledBorder("Выбранные элементы:"));

        JPanel buttonPanel = new JPanel();
        selectButton = new JButton("Добавить выбранное");
        clearButton = new JButton("Очистить");
        
        buttonPanel.add(selectButton);
        buttonPanel.add(clearButton);

        add(scrollPane, BorderLayout.CENTER);
        add(textField, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        selectButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addSelectedItems();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textField.setText("");
            }
        });
        
        setLocationRelativeTo(null);
    }
    
    private void addSelectedItems() {
        java.util.List<String> selectedItems = list.getSelectedValuesList();
        
        if (selectedItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Выберите хотя бы один элемент!", 
                "Предупреждение", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        String currentText = textField.getText();
        StringBuilder newText = new StringBuilder(currentText);
        
        if (currentText.length() > 0) {
            newText.append(", ");
        }
        
        for (int i = 0; i < selectedItems.size(); i++) {
            newText.append(selectedItems.get(i));
            if (i < selectedItems.size() - 1) {
                newText.append(", ");
            }
        }

        if (newText.length() > 100) {
            JOptionPane.showMessageDialog(this, 
                "Внимание! Суммарное количество символов превышает 100.\n" +
                "Текущая длина: " + newText.length() + " символов", 
                "Превышение лимита", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        textField.setText(newText.toString());
        list.clearSelection();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MultiSelectApp().setVisible(true);
            }
        });
    }
}
