package com.example.dormitory;

import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;

@Entity
class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    public String name;
    public String department;
}

@Entity
class Dorm {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    public String roomNumber;
    public int capacity;
}

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = "employee_id"))
class Stay {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    public Long employeeId;
    public Long dormId;
}

interface EmployeeRepository extends JpaRepository<Employee, Long> {}
interface DormRepository extends JpaRepository<Dorm, Long> {}
interface StayRepository extends JpaRepository<Stay, Long> {
    long countByDormId(Long dormId);
}

