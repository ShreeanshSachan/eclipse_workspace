package java101;

class ConstructorChaining {

    int id;
    String name;
    String course;

    ConstructorChaining() {
        this(0, "Unknown", "Not Assigned");
        System.out.println("Default constructor");
    }

    ConstructorChaining(int id) {
        this(id, "Unknown", "Not Assigned");
        System.out.println("Single parameter constructor");
    }

    ConstructorChaining(int id, String name) {
        this(id, name, "Not Assigned");
        System.out.println("Two parameter constructor");
    }

    ConstructorChaining(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
        System.out.println("Three parameter constructor");
    }

    void display() {
        System.out.println(id + " " + name + " " + course);
    }

    public static void main(String[] args) {
        ConstructorChaining s = new ConstructorChaining(101);
        s.display();
    }
}

