@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/add")
    public String addEmployee() {
        return "Employee Added (ADMIN only)";
    }

    @GetMapping("/delete")
    public String deleteEmployee() {
        return "Employee Deleted (ADMIN only)";
    }
}