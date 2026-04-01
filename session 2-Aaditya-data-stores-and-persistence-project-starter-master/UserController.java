import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private PetService petService;

    @PostMapping("/customer")
    public Customer saveCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    @GetMapping("/customer")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/customer/pet/{petId}")
    public Customer getOwnerByPetId(@PathVariable Long petId) {
        return customerService.getOwnerByPetId(petId);
    }

    @PostMapping("/pet")
    public Pet savePet(@RequestBody Pet pet, @RequestParam Long customerId) {
        return petService.savePet(pet, customerId);
    }

    @GetMapping("/pet/{petId}")
    public Pet getPet(@PathVariable Long petId) {
        return petService.getPet(petId);
    }
}