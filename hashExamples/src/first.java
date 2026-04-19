import java.util.Scanner;

class Person implements Comparable<Person> {
    // поставете ги потребните полиња овде
    // declare the required fields here
    String name;
    int age;

    // имплементирајте соодветен конструктор
    // implement the constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        // имплементирајте го toString методот според барањето во текстот
        // implement the toString method as requested in the text
        return "<"+name+","+age+">";
    }


    // имплементирајте ги следните два методи за да работи табелата правилно
    // implement the following two methods to make the table work properly
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Person)) return false;
        Person e = (Person) o;
        return this.age == e.age && this.name.equals(e.name);
    }
    @Override
    public int hashCode() {
        return ((int)name.charAt(0)) * age;
    }
    @Override
    public int compareTo(Person o) {
        int r = this.name.compareTo(o.name);
        if (r != 0) return r;
        return Integer.compare(this.age, o.age);
    }
}

class Project {
    int workTime;
    int payPerHour;

    Project(int  workTime, int payPerHour) {
        this.workTime = workTime;
        this.payPerHour = payPerHour;
    }


    @Override
    public String toString() {
        return "<" + workTime + "," + payPerHour + ">";
    }

    int pay() {
        return workTime * payPerHour;
    }
}

public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CBHT<Person,Project> table = new CBHT<>(10);

        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            Person p = new Person(data[0], Integer.parseInt(data[1]));
            Project pt = new Project(Integer.parseInt(data[2]), Integer.parseInt(data[3]));
            SLLNode<MapEntry<Person,Project>> index = table.search(p);
            if (index == null) {
                table.insert(p,pt);
            } else {
                Project temp = index.element.value;
                if (pt.pay() > temp.pay()) {
                    table.insert(p,pt);
                }
            }
        }

        System.out.println(table);
    }
}