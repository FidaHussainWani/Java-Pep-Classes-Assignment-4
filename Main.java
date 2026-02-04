import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = List.of(
            new Employee(1, "Fida", "IT", 70000, List.of("Java", "Spring")),
            new Employee(2, "Ilyas", "HR", 40000, List.of("Recruitment")),
            new Employee(3, "Sameer", "IT", 90000, List.of("Java", "Docker")),
            new Employee(4, "Sahil", "Finance", 60000, List.of("Excel", "Accounts")),
            new Employee(5, "Ariyan", "IT", 70000, List.of("Java", "Spring"))
        );

        System.out.println(StreamTasks.highSalary(employees));
        System.out.println(StreamTasks.names(employees));
        System.out.println(StreamTasks.uniqueNames(employees));
        System.out.println(StreamTasks.sortBySalaryDesc(employees));
        System.out.println(StreamTasks.secondAndThirdHighest(employees));
        System.out.println(StreamTasks.allSkills(employees));
        System.out.println(StreamTasks.totalSalary(employees));
        System.out.println(StreamTasks.averageSalary(employees));
        System.out.println(StreamTasks.groupByDept(employees));
        System.out.println(StreamTasks.highestPaidByDept(employees));
        System.out.println(StreamTasks.topSkills(employees));
        System.out.println(StreamTasks.departmentReport(employees));
    }
}
