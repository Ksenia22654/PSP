import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;    

public class UserRegistration extends JFrame { 
    private JTextField nameField;  
    private JTextField emailField;  
    private JPasswordField passwordField; 
    private JComboBox<String> countryBox; 
    private JCheckBox agreeCheckBox;  
    private JRadioButton maleRadio; 
    private JRadioButton femaleRadio; 
    private JTextArea infoArea;  
    private JButton registerButton;
    private JButton clearButton; 
    private JButton loadButton;
    
    private static final String FILE_NAME = "users.txt";
    
    public UserRegistration() {  
        setTitle("Регистрация пользователя"); 
        setSize(500, 600);  
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        setLayout(new BorderLayout(10, 10)); 

        JPanel formPanel = new JPanel(); 
        formPanel.setLayout(new GridLayout(8, 2, 5, 5)); 
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Имя:"));  
        nameField = new JTextField(); 
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email:")); 
        emailField = new JTextField();  
        formPanel.add(emailField);

        formPanel.add(new JLabel("Пароль:")); 
        passwordField = new JPasswordField(); 
        formPanel.add(passwordField);
        
        formPanel.add(new JLabel("Страна:"));  
        String[] countries = {"Беларусь", "Россия", "Украина", "Польша", "Литва"};
        countryBox = new JComboBox<>(countries); 
        formPanel.add(countryBox);

        formPanel.add(new JLabel("Пол:")); 
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        maleRadio = new JRadioButton("Мужской", true);
        femaleRadio = new JRadioButton("Женский"); 
        ButtonGroup genderGroup = new ButtonGroup(); 
        genderGroup.add(maleRadio);  
        genderGroup.add(femaleRadio);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        formPanel.add(genderPanel);

        formPanel.add(new JLabel(""));  
        agreeCheckBox = new JCheckBox("Согласен с условиями"); 
        formPanel.add(agreeCheckBox);

        JPanel buttonPanel = new JPanel(new FlowLayout()); 
        registerButton = new JButton("Зарегистрировать"); 
        clearButton = new JButton("Очистить");
        loadButton = new JButton("Загрузить данные"); 
        buttonPanel.add(registerButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(loadButton);
        formPanel.add(new JLabel("")); 
        formPanel.add(buttonPanel);

        infoArea = new JTextArea(10, 40); 
        infoArea.setEditable(false); 
        JScrollPane scrollPane = new JScrollPane(infoArea); 
        scrollPane.setBorder(BorderFactory.createTitledBorder("Зарегистрированные пользователи:")); 

        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER); 

        registerButton.addActionListener(e -> registerUser());  
        clearButton.addActionListener(e -> clearForm()); 
        loadButton.addActionListener(e -> loadUsers());  

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { 
                int result = JOptionPane.showConfirmDialog( 
                    UserRegistration.this,
                    "Вы уверены, что хотите выйти?",
                    "Подтверждение выхода",
                    JOptionPane.YES_NO_OPTION
                );
                if (result == JOptionPane.YES_OPTION) { 
                    System.exit(0); 
                } 
            }
        });
        
        setLocationRelativeTo(null); 
        loadUsers();  
    }

    private void registerUser() {
        String name = nameField.getText().trim(); 
        String email = emailField.getText().trim();  
        String password = new String(passwordField.getPassword()); 
        String country = (String) countryBox.getSelectedItem();  
        String gender = maleRadio.isSelected() ? "Мужской" : "Женский"; 
        boolean agreed = agreeCheckBox.isSelected(); 

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {  
            JOptionPane.showMessageDialog(this, "Заполните все поля!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!agreed) {  
            JOptionPane.showMessageDialog(this, "Необходимо согласиться с условиями!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String userData = String.format("Имя: %s | Email: %s | Страна: %s | Пол: %s\n",
            name, email, country, gender);
        
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(userData);
            bw.flush(); 
            
            JOptionPane.showMessageDialog(this, "Регистрация успешна!", "Успех", JOptionPane.INFORMATION_MESSAGE);
            clearForm(); 
            loadUsers(); 
        } catch (IOException ex) { 
            JOptionPane.showMessageDialog(this, "Ошибка сохранения: " + ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        nameField.setText(""); 
        emailField.setText("");  
        passwordField.setText("");  
        countryBox.setSelectedIndex(0);  
        maleRadio.setSelected(true); 
        agreeCheckBox.setSelected(false); 
    }

    private void loadUsers() {
        infoArea.setText(""); 
        
        File file = new File(FILE_NAME); 
        if (!file.exists()) { 
            infoArea.setText("Нет зарегистрированных пользователей.");
            return;
        }
        
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {  
            String line;
            while ((line = br.readLine()) != null) {  
                infoArea.append(line + "\n");  
            }
        } catch (IOException ex) {  
            JOptionPane.showMessageDialog(this, "Ошибка загрузки: " + ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) { 
        SwingUtilities.invokeLater(() -> { 
            new UserRegistration().setVisible(true);
        });
    }
}
