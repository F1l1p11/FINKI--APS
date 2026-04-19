import java.util.Scanner;

public class first {

    static class Employee implements Comparable<Employee> {
        String name;
        int age;

        public Employee(String name, int age) {
            this.name = name;
            this.age = age;
        }
        @Override
        public String toString () {
            return ("<" + name + ", " + age + ">");
        }

        @Override
        public int hashCode () {
            return age * (int) name.charAt(0);
        }

        @Override
        public boolean equals (Object o) {
            if (!(o instanceof Employee)) return false;
            Employee e = (Employee) o;
            return this.age == e.age && this.name.equals(e.name);
        }

        @Override
        public int compareTo(Employee o) {
            int r = this.name.compareTo(o.name);
            if (r != 0) return r;
            return Integer.compare(this.age, o.age);
        }
    }

    static class Project {
        int time;
        int payPerHour;

        public Project(int time, int payPerHour) {
            this.time = time;
            this.payPerHour = payPerHour;
        }

        public int totalPay () {
            return this.time * this.payPerHour;
        }
        @Override
        public String toString () {
            return ("<" + time + ", " + payPerHour + ">");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CBHT<Employee,Project> table = new CBHT<>(10);
        int n  = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            Employee e = new Employee(data[0], Integer.parseInt(data[1]));
            Project p = new Project(Integer.parseInt(data[2]), Integer.parseInt(data[3]));

            SLLNode<MapEntry<Employee,Project>> node = table.search(e);

            if (node == null) {
                table.insert(e,p);
            } else {
                Project best = node.element.value;
                if (best.totalPay() < p.totalPay()) {
                    table.insert(e,p);
                }
            }
        }

        System.out.println(table);
    }
}