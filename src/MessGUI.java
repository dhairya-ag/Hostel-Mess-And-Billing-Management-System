import javax.swing.*;
import java.awt.*;

public class MessGUI extends JFrame {
    private final BillingSystem system = new BillingSystem();

    public MessGUI() {
        setTitle("Hostel Mess and Billing Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(460, 320);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(24, 36, 24, 36));

        JLabel heading = new JLabel("Hostel Mess Manager", SwingConstants.CENTER);
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 20f));
        panel.add(heading);

        JButton addStudentButton = new JButton("Add Student");
        JButton markMealButton = new JButton("Mark Meal");
        JButton billButton = new JButton("Generate Bill");

        addStudentButton.addActionListener(event -> addStudent());
        markMealButton.addActionListener(event -> markMeal());
        billButton.addActionListener(event -> generateBill());

        panel.add(addStudentButton);
        panel.add(markMealButton);
        panel.add(billButton);
        add(panel);
    }

    private void addStudent() {
        String id = prompt("Enter Student ID:");
        if (id == null) return;

        String name = prompt("Enter Student Name:");
        if (name == null) return;

        try {
            Student student = new Student(id, name);
            if (!system.addStudent(student)) {
                showMessage("A student with ID " + student.getId() + " already exists.", true);
                return;
            }
            showMessage("Student added: " + student.getName(), false);
        } catch (IllegalArgumentException exception) {
            showMessage(exception.getMessage(), true);
        }
    }

    private void markMeal() {
        String id = prompt("Enter Student ID:");
        if (id == null) return;

        Student student = system.findStudent(id);
        if (student == null) {
            showMessage("No student found with that ID.", true);
            return;
        }
        system.markMeal(id);
        showMessage("Meal marked for " + student.getName() + ". Meals this month: "
                + student.getMeals(), false);
    }

    private void generateBill() {
        String id = prompt("Enter Student ID:");
        if (id == null) return;

        Student student = system.findStudent(id);
        if (student == null) {
            showMessage("No student found with that ID.", true);
            return;
        }

        int amount = system.calculateBill(id);
        showMessage("Student: " + student.getName()
                + "\nMeals recorded: " + student.getMeals()
                + "\nRate per meal: " + system.getMealCost()
                + "\nTotal bill: " + amount, false);
    }

    private String prompt(String message) {
        String value = JOptionPane.showInputDialog(this, message);
        if (value == null) return null;

        value = value.trim();
        if (value.isEmpty()) {
            showMessage("This field cannot be empty.", true);
            return null;
        }
        return value;
    }

    private void showMessage(String message, boolean error) {
        JOptionPane.showMessageDialog(this, message,
                error ? "Input issue" : "Hostel Mess",
                error ? JOptionPane.ERROR_MESSAGE : JOptionPane.INFORMATION_MESSAGE);
    }
}
