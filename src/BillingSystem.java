import java.util.HashMap;
import java.util.Map;

public class BillingSystem {
    private final Map<String, Student> students = new HashMap<>();
    private final int mealCost;

    public BillingSystem() {
        this(50);
    }

    public BillingSystem(int mealCost) {
        if (mealCost < 0) {
            throw new IllegalArgumentException("Meal cost cannot be negative.");
        }
        this.mealCost = mealCost;
    }

    public boolean addStudent(Student student) {
        if (student == null || students.containsKey(student.getId())) {
            return false;
        }
        students.put(student.getId(), student);
        return true;
    }

    public boolean markMeal(String id) {
        Student student = findStudent(id);
        if (student == null) {
            return false;
        }
        student.addMeal();
        return true;
    }

    public Student findStudent(String id) {
        if (id == null) {
            return null;
        }
        return students.get(id.trim());
    }

    public int calculateBill(String id) {
        Student student = findStudent(id);
        return student == null ? 0 : student.getMeals() * mealCost;
    }

    public int getMealCost() {
        return mealCost;
    }
}
