package com.example.dormitory;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api")
class ManagementController {
    private final EmployeeRepository employees;
    private final DormRepository dorms;
    private final StayRepository stays;

    ManagementController(EmployeeRepository employees, DormRepository dorms, StayRepository stays) {
        this.employees = employees;
        this.dorms = dorms;
        this.stays = stays;
    }

    @GetMapping("/employees") List<Employee> employees() { return employees.findAll(); }
    @GetMapping("/dorms") List<Dorm> dorms() { return dorms.findAll(); }
    @GetMapping("/stays") List<Stay> stays() { return stays.findAll(); }

    @PostMapping("/employees") Employee employee(@RequestBody Employee e) {
        if (e.name == null || e.name.isBlank()) throw bad("请输入员工姓名");
        e.id = null;
        return employees.save(e);
    }

    @PostMapping("/dorms") Dorm dorm(@RequestBody Dorm d) {
        if (d.roomNumber == null || d.roomNumber.isBlank() || d.capacity < 1) throw bad("请输入房间号和有效容量");
        d.id = null;
        return dorms.save(d);
    }

    @PostMapping("/stays") synchronized Stay stay(@RequestBody Stay s) {
        if (s.employeeId == null || s.dormId == null || !employees.existsById(s.employeeId)) throw bad("员工不存在");
        Dorm d = dorms.findById(s.dormId).orElseThrow(() -> bad("宿舍不存在"));
        if (stays.findAll().stream().anyMatch(x -> x.employeeId.equals(s.employeeId))) throw bad("员工已入住");
        if (stays.countByDormId(d.id) >= d.capacity) throw bad("宿舍已满");
        s.id = null;
        return stays.save(s);
    }

    @DeleteMapping("/stays/{id}") void checkout(@PathVariable Long id) { stays.deleteById(id); }
    private ResponseStatusException bad(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
