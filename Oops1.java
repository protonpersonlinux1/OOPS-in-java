class Employee {
    String name;
    float salary;
    int empno;
    
    Employee (int empno, String name, float salary){
        System.out.println("******");
        this.empno = empno;
        this.salary = salary;
        this.name = name;

    }

    void display(){
        System.out.println("empno: " + empno + ", name: " + name + ", salary: " + salary);

    }
}

class Oops1 {
    public static void main(String[] args) {
        Employee emp1 = new Employee(1, "hello", 1000f);
        Employee emp2 = new Employee(2, "world", 2000f);
        Employee emp3 = new Employee(3, "java", 3000f);

        emp1.display();
        emp2.display();
        emp3.display();
    }
}