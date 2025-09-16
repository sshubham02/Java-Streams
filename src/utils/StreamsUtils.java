package utils;

import model.Employee;

import java.util.HashMap;
import java.util.Map;

public class StreamsUtils {

    public static Map<String, Employee> getEmployeeList() {

        Map<String, Employee> employeeMap = new HashMap<>();

        // ---------------- STATIC ENTRIES (50 employees with alphanumeric IDs) ----------------
        employeeMap.put("EMP1000", new Employee("EMP1000", "Alice", "IT", 75000));
        employeeMap.put("EMP1001", new Employee("EMP1001", "Bob", "HR", 50000));
        employeeMap.put("EMP1002", new Employee("EMP1002", "Charlie", "Finance", 82000));
        employeeMap.put("EMP1003", new Employee("EMP1003", "David", "Sales", 61000));
        employeeMap.put("EMP1004", new Employee("EMP1004", "Eva", "Marketing", 72000));
        employeeMap.put("EMP1005", new Employee("EMP1005", "Frank", "IT", 66000));
        employeeMap.put("EMP1006", new Employee("EMP1006", "Grace", "HR", 54000));
        employeeMap.put("EMP1007", new Employee("EMP1007", "Hannah", "Finance", 88000));
        employeeMap.put("EMP1008", new Employee("EMP1008", "Ian", "Sales", 47000));
        employeeMap.put("EMP1009", new Employee("EMP1009", "Jack", "Marketing", 79000));

        employeeMap.put("EMP1010", new Employee("EMP1010", "Karen", "IT", 81000));
        employeeMap.put("EMP1011", new Employee("EMP1011", "Leo", "HR", 52000));
        employeeMap.put("EMP1012", new Employee("EMP1012", "Mona", "Finance", 93000));
        employeeMap.put("EMP1013", new Employee("EMP1013", "Nina", "Sales", 61000));
        employeeMap.put("EMP1014", new Employee("EMP1014", "Oscar", "Marketing", 71000));
        employeeMap.put("EMP1015", new Employee("EMP1015", "Paul", "IT", 83000));
        employeeMap.put("EMP1016", new Employee("EMP1016", "Quincy", "HR", 58000));
        employeeMap.put("EMP1017", new Employee("EMP1017", "Rachel", "Finance", 97000));
        employeeMap.put("EMP1018", new Employee("EMP1018", "Sam", "Sales", 64000));
        employeeMap.put("EMP1019", new Employee("EMP1019", "Tina", "Marketing", 76000));

        employeeMap.put("EMP1020", new Employee("EMP1020", "Uma", "IT", 90000));
        employeeMap.put("EMP1021", new Employee("EMP1021", "Victor", "HR", 53000));
        employeeMap.put("EMP1022", new Employee("EMP1022", "Wendy", "Finance", 87000));
        employeeMap.put("EMP1023", new Employee("EMP1023", "Xander", "Sales", 68000));
        employeeMap.put("EMP1024", new Employee("EMP1024", "Yara", "Marketing", 80000));
        employeeMap.put("EMP1025", new Employee("EMP1025", "Zane", "IT", 94000));
        employeeMap.put("EMP1026", new Employee("EMP1026", "Alan", "HR", 51000));
        employeeMap.put("EMP1027", new Employee("EMP1027", "Bella", "Finance", 86000));
        employeeMap.put("EMP1028", new Employee("EMP1028", "Carl", "Sales", 60000));
        employeeMap.put("EMP1029", new Employee("EMP1029", "Daisy", "Marketing", 77000));

        employeeMap.put("EMP1030", new Employee("EMP1030", "Ethan", "IT", 72000));
        employeeMap.put("EMP1031", new Employee("EMP1031", "Fiona", "HR", 56000));
        employeeMap.put("EMP1032", new Employee("EMP1032", "George", "Finance", 93000));
        employeeMap.put("EMP1033", new Employee("EMP1033", "Helen", "Sales", 64000));
        employeeMap.put("EMP1034", new Employee("EMP1034", "Isaac", "Marketing", 71000));
        employeeMap.put("EMP1035", new Employee("EMP1035", "Julia", "IT", 88000));
        employeeMap.put("EMP1036", new Employee("EMP1036", "Kevin", "HR", 52000));
        employeeMap.put("EMP1037", new Employee("EMP1037", "Lara", "Finance", 95000));
        employeeMap.put("EMP1038", new Employee("EMP1038", "Mike", "Sales", 67000));
        employeeMap.put("EMP1039", new Employee("EMP1039", "Nora", "Marketing", 73000));

        employeeMap.put("EMP1040", new Employee("EMP1040", "Oliver", "IT", 92000));
        employeeMap.put("EMP1041", new Employee("EMP1041", "Penny", "HR", 55000));
        employeeMap.put("EMP1042", new Employee("EMP1042", "Quinn", "Finance", 87000));
        employeeMap.put("EMP1043", new Employee("EMP1043", "Rita", "Sales", 62000));
        employeeMap.put("EMP1044", new Employee("EMP1044", "Steve", "Marketing", 70000));
        employeeMap.put("EMP1045", new Employee("EMP1045", "Tracy", "IT", 91000));
        employeeMap.put("EMP1046", new Employee("EMP1046", "Umar", "HR", 57000));
        employeeMap.put("EMP1047", new Employee("EMP1047", "Vera", "Finance", 96000));
        employeeMap.put("EMP1048", new Employee("EMP1048", "Will", "Sales", 69000));
        employeeMap.put("EMP1049", new Employee("EMP1049", "Xenia", "Marketing", 74000));

        // ---------------- PRINT ----------------
        employeeMap.forEach((id, emp) -> System.out.println(id + " -> " + emp));
        return employeeMap;
    }
}
