package jar.exception;


import org.springframework.web.bind.annotation.*;


@RestControllerAdvice

public class GlobalExceptionHandler{


@ExceptionHandler(EmployeeNotFoundException.class)

public String handle(EmployeeNotFoundException e){


return e.getMessage();


}


}