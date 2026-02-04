import java.util.*;
import java.util.stream.*;

public class StreamTasks {

    static List<Employee> highSalary(List<Employee> list) {
        return list.stream()
                   .filter(e -> e.salary > 60000)
                   .toList();
    }

    static List<String> names(List<Employee> list) {
        return list.stream()
                   .map(e -> e.name)
                   .toList();
    }

    static List<String> uniqueNames(List<Employee> list) {
        return list.stream()
                   .map(e -> e.name)
                   .distinct()
                   .toList();
    }

    static List<Employee> sortBySalaryDesc(List<Employee> list) {
        return list.stream()
                   .sorted((a, b) -> b.salary - a.salary)
                   .toList();
    }

    static List<Employee> secondAndThirdHighest(List<Employee> list) {
        return list.stream()
                   .sorted((a, b) -> b.salary - a.salary)
                   .skip(1)
                   .limit(2)
                   .toList();
    }

    static Set<String> allSkills(List<Employee> list) {
        return list.stream()
                   .flatMap(e -> e.skills.stream())
                   .collect(Collectors.toSet());
    }

    static int totalSalary(List<Employee> list) {
        return list.stream()
                   .map(e -> e.salary)
                   .reduce(0, Integer::sum);
    }

    static double averageSalary(List<Employee> list) {
        return list.stream()
                   .map(e -> e.salary)
                   .reduce(0, Integer::sum)
                   / (double) list.size();
    }

    static Map<String, List<Employee>> groupByDept(List<Employee> list) {
        return list.stream()
                   .collect(Collectors.groupingBy(e -> e.dept));
    }

    static Map<String, Employee> highestPaidByDept(List<Employee> list) {
        return list.stream()
                   .collect(Collectors.groupingBy(
                       e -> e.dept,
                       Collectors.collectingAndThen(
                           Collectors.maxBy((a, b) -> a.salary - b.salary),
                           opt -> opt.orElse(null)
                       )
                   ));
    }

    static List<String> topSkills(List<Employee> list) {
        return list.stream()
                   .filter(e -> e.dept.equals("IT"))
                   .filter(e -> e.salary > 60000)
                   .flatMap(e -> e.skills.stream())
                   .distinct()
                   .sorted()
                   .limit(3)
                   .toList();
    }

    static Map<String, Map<String, Double>> departmentReport(List<Employee> list) {
        return list.stream()
                   .collect(Collectors.groupingBy(
                       e -> e.dept,
                       Collectors.collectingAndThen(
                           Collectors.toList(),
                           l -> {
                               double total = l.stream()
                                               .map(e -> e.salary)
                                               .reduce(0, Integer::sum);

                               Map<String, Double> map = new HashMap<>();
                               map.put("total", total);
                               map.put("average", total / l.size());
                               map.put("count", (double) l.size());
                               return map;
                           }
                       )
                   ));
    }
}
