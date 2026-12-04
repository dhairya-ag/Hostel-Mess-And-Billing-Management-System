public class Student {
    private final String id;
    private final String name;
    private int meals;

    public Student(String id, String name) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.meals = 0;
    }

    public void addMeal() {
        meals++;
    }

    public int getMeals() {
        return meals;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
