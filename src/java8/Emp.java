package java8;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Emp {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.stream().collect(Collectors.toMap(Employee::getId, Employee::getName));

        list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed().thenComparing(Employee::getAge)).toList();

        String collect = list.stream().map(Employee::getName).collect(Collectors.joining());

        list.stream().collect(Collectors.groupingBy(Employee::getAge));

    }
}
class Employee{
  private  int id;
  private String name;
  private LocalDateTime updatedAt;
  private double salary;
  private int age;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}