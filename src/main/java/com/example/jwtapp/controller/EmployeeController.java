@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @GetMapping("/profile")
    public String profile() {
        return "Employee Profile (EMPLOYEE only)";
    }
}