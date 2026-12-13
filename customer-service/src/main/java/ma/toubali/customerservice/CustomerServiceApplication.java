package ma.toubali.customerservice;

import ma.toubali.customerservice.entities.Customer;
import ma.toubali.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CustomerRepository customerRepository) {
        return args -> {
            customerRepository.save(Customer.builder()
                    .name("Hanane").email("hanane@gmail.com").build());

            customerRepository.save(Customer.builder()
                    .name("Fati").email("fati@gmail.com").build());

            customerRepository.save(Customer.builder()
                    .name("Salma").email("salma@gmail.com").build());
        };
    }
}
