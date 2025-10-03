package hcmute.edu.vn.week7.Controller;

import hcmute.edu.vn.week7.Entity.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@EnableMethodSecurity
public class CustomerController {
    private final List<Customer> customers = List.of(
            Customer.builder().id("001").name("Nguyễn Hữu Trung").phoneNumber("0908617108").email("trungnh@hcmute.edu.vn").build(),
            Customer.builder().id("002").name("Hữu Trung").phoneNumber("0908617108").email("trungnh@hcmute.edu.vn").build()
    );

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("hello");
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/customer/all")
    public List<Customer> getCustomerList() {
        return this.customers;
    }
    @GetMapping("/indexJSP")
    public String showIntroJSP(Model model) {
        return "indexJSP";
    }
    @GetMapping("/indexThy")
    public String showIntroThy(Model model) {
        model.addAttribute("lecturerName", "ThS. Nguyễn Hữu Trung");
        model.addAttribute("department", "Khoa Công Nghệ Thông Tin");
        model.addAttribute("university", "Trường Đại học Sư phạm Kỹ thuật TP.HCM");
        model.addAttribute("phone", "090.861.7108");
        model.addAttribute("email", "trungnh@hcmute.edu.vn");
        model.addAttribute("youtube", "https://www.youtube.com/@baigiai");
        return "indexThy";
    }
}