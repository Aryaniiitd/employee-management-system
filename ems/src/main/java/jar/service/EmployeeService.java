package jar.service;


import java.util.List;


import org.springframework.stereotype.Service;


import jar.entity.Employee;
import jar.repository.EmployeeRepository;


@Service
public class EmployeeService {


    private final EmployeeRepository repository;



    public EmployeeService(EmployeeRepository repository){

        this.repository = repository;

    }



    // CREATE

    public Employee addEmployee(Employee employee){


        System.out.println("CHECKPOINT: Service received employee");


        return repository.save(employee);


    }




    // READ ALL

    public List<Employee> getEmployees(){


        return repository.findAll();


    }




    // READ ONE

    public Employee getEmployeeById(Long id){


        return repository.findById(id).orElse(null);


    }
    // UPDATE

public Employee updateEmployee(Long id, Employee newEmployee){


    Employee oldEmployee =
    repository.findById(id).orElse(null);


    if(oldEmployee == null){

        return null;

    }


    oldEmployee.setName(newEmployee.getName());

    oldEmployee.setEmail(newEmployee.getEmail());

    oldEmployee.setDepartment(newEmployee.getDepartment());

    oldEmployee.setDesignation(newEmployee.getDesignation());

    oldEmployee.setSalary(newEmployee.getSalary());


    System.out.println("CHECKPOINT: Employee updated");


    return repository.save(oldEmployee);


}



    // DELETE

    public void deleteEmployee(Long id){


        repository.deleteById(id);


    }


}