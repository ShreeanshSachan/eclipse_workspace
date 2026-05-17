package java101;

class Employee {
    protected String name;
    protected double salary;
    
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public void work() {
        System.out.println(name + " is working");
    }
}

class Manager extends Employee {
    private int teamSize;
    
    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }
    
    public void leadTeam() {
        System.out.println(name + " leading team of " + teamSize);
    }
}

class Developer extends Employee {
    private String programmingLanguage;
    
    public Developer(String name, double salary, String language) {
        super(name, salary);
        this.programmingLanguage = language;
    }
    
    public void code() {
        System.out.println(name + " coding in " + programmingLanguage);
    }
}

class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        Manager mgr = new Manager("Alice", 80000, 10);
        Developer dev = new Developer("Bob", 60000, "Java");
        
        mgr.work();
        mgr.leadTeam();
        dev.work();
        dev.code();
    }
}
