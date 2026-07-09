package jar.controller;



import java.util.List;



import org.springframework.web.bind.annotation.*;


import jar.entity.Employee;

import jar.service.EmployeeService;



@RestController

@RequestMapping("/employees")

public class EmployeeController {



    private final EmployeeService service;




    public EmployeeController(EmployeeService service){


        this.service = service;


    }



    // CREATE EMPLOYEE


    @PostMapping

    public Employee createEmployee(@RequestBody Employee employee){


        System.out.println("CHECKPOINT: Controller received request");


        return service.addEmployee(employee);


    }





    // GET ALL EMPLOYEES


    @GetMapping


    public List<Employee> getAllEmployees(){


        return service.getEmployees();


    }





    // GET EMPLOYEE BY ID


    @GetMapping("/{id}")


    public Employee getEmployee(@PathVariable Long id){



        return service.getEmployeeById(id);


    }
    // UPDATE EMPLOYEE


@PutMapping("/{id}")

public Employee updateEmployee(
@PathVariable Long id,
@RequestBody Employee employee){


    return service.updateEmployee(id,employee);


}





    // DELETE EMPLOYEE


    @DeleteMapping("/{id}")


    public String deleteEmployee(@PathVariable Long id){



        service.deleteEmployee(id);



        return "Employee deleted successfully";


    }



}