import java.util.*;
import java.util.stream.*;

public class Main {

    // =============================
    // INNER CLASS #1: User
    // Implements Comparable
    // =============================
    public class User implements Comparable<User> {
        private String name;
        private String email;
        private int age;
        private String address;
        private String role;
        private String phone;
        private double salary;

        public User(String name, String email, int age,
                    String address, String role, String phone, double salary) {
            this.name = name;
            this.email = email;
            this.age = age;
            this.address = address;
            this.role = role;
            this.phone = phone;
            this.salary = salary;
        }

        // ---- Getters / Setters ----
        public String getName() { return name; }
        public void setName(String name){ this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email){ this.email = email; }

        public int getAge() { return age; }
        public void setAge(int age){ this.age = age; }

        public String getAddress() { return address; }
        public void setAddress(String address){ this.address = address; }

        public String getRole() { return role; }
        public void setRole(String role){ this.role = role; }

        public String getPhone() { return phone; }
        public void setPhone(String phone){ this.phone = phone; }

        public double getSalary() { return salary; }
        public void setSalary(double salary){ this.salary = salary; }

        @Override
        public String toString() {
            return "User{" +
                    "name='" + name + '\'' +
                    ", email='" + email + '\'' +
                    ", age=" + age +
                    ", address='" + address + '\'' +
                    ", role='" + role + '\'' +
                    ", phone='" + phone + '\'' +
                    ", salary=" + salary +
                    '}';
        }

        // ===== Comparable (sort by name) =====
        @Override
        public int compareTo(User other) {
            return this.name.compareTo(other.name);
        }
    }

    // =============================
    // INNER CLASS #2: Address
    // =============================
    public class Address {
        private String city;
        private String country;

        public Address(String city, String country) {
            this.city = city;
            this.country = country;
        }
        public String getCity() { return city; }
        public String getCountry() { return country; }

        @Override
        public String toString() {
            return city + ", " + country;
        }
    }

    // =============================
    // INNER CLASS #3: Role
    // =============================
    public class Role {
        private String name;c-reshB
        private int level;

        public Role(String name, int level) {
            this.name = name;
            this.level = level;
        }

        public String getName() { return name; }
        public int getLevel() { return level; }

        @Override
        public String toString() {
            return name + " (level " + level + ")";
        }
    }

    // =============================
    // MAIN - STREAM PRACTICE
    // =============================
    public static void main(String[] args) {
        Main main = new Main();

        List<User> users = Arrays.asList(
                main.new User("Alice", "alice@mail.com", 25, "NY", "Admin", "555-1111", 70000),
                main.new User("Bob", "bob@mail.com", 32, "LA", "User", "555-2222", 50000),
                main.new User("Charlie", "charlie@mail.com", 28, "NY", "Manager", "555-3333", 90000),
                main.new User("David", "david@mail.com", 40, "Chicago", "Admin", "555-4444", 85000),
                main.new User("Eve", "eve@mail.com", 22, "LA", "User", "555-5555", 45000)
        );

        System.out.println("\n=========== COMPARABLE (By Name) ===========");
        List<User> sortedByName = new ArrayList<>(users);
        Collections.sort(sortedByName);                    // Comparable
        sortedByName.forEach(System.out::println);

        System.out.println("\n=========== COMPARATOR (By Age) ===========");
        List<User> sortedByAge = users.stream()
                .sorted(Comparator.comparing(User::getAge))
                .collect(Collectors.toList());
        sortedByAge.forEach(System.out::println);

        System.out.println("\n=========== COMPARATOR ANONYMOUS CLASS (By Salary DESC) ===========");
        List<User> bySalaryDesc = users.stream()
                .sorted(new Comparator<User>() {
                    @Override
                    public int compare(User u1, User u2) {
                        return Double.compare(u2.getSalary(), u1.getSalary());
                    }
                })
                .collect(Collectors.toList());
        bySalaryDesc.forEach(System.out::println);

        System.out.println("\n=========== COMPARATOR LAMBDA (By Role then Age) ===========");
        List<User> roleThenAge = users.stream()
                .sorted((u1, u2) -> {
                    int roleCompare = u1.getRole().compareTo(u2.getRole());
                    if (roleCompare != 0) return roleCompare;
                    return Integer.compare(u1.getAge(), u2.getAge());
                })
                .collect(Collectors.toList());
        roleThenAge.forEach(System.out::println);

        System.out.println("\n=========== GROUPING BY ROLE ===========");
        Map<String, List<User>> byRole =
                users.stream().collect(Collectors.groupingBy(User::getRole));
        byRole.forEach((role, list) -> {
            System.out.println(role + ": " + list);
        });

        System.out.println("\n=========== GROUPING BY CITY ===========");
        Map<String, List<User>> byCity =
                users.stream().collect(Collectors.groupingBy(User::getAddress));
        byCity.forEach((city, list) -> System.out.println(city + ": " + list));

        System.out.println("\n=========== PARTITIONING (Age > 30) ===========");
        Map<Boolean, List<User>> partitioned =
                users.stream().collect(Collectors.partitioningBy(u -> u.getAge() > 30));
        partitioned.forEach((cond, list) -> System.out.println(cond + ": " + list));

        System.out.println("\n=========== REDUCING (Total Salary) ===========");
        double totalSalary = users.stream()
                .map(User::getSalary)
                .reduce(0.0, Double::sum);
        System.out.println("Total Salary: " + totalSalary);

        System.out.println("\n=========== HIGHEST SALARY (reduce) ===========");
        double maxSalary = users.stream()
                .map(User::getSalary)
                .reduce(Double.MIN_VALUE, Double::max);
        System.out.println("Max Salary: " + maxSalary);

        System.out.println("\n=========== COLLECT TO MAP (name -> salary) ===========");
        Map<String, Double> salaryMap = users.stream()
                .collect(Collectors.toMap(User::getName, User::getSalary));
        System.out.println(salaryMap);

        System.out.println("\n=========== COLLECT JOINING (Names) ===========");
        String names = users.stream()
                .map(User::getName)
                .collect(Collectors.joining(", "));
        System.out.println(names);
    }
}
