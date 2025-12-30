package com.wgu.vacation.bootstrap;

import com.wgu.vacation.dao.CustomerRepository;
import com.wgu.vacation.dao.DivisionRepository;
import com.wgu.vacation.entities.Customer;
import com.wgu.vacation.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Bootstrap implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public Bootstrap(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        //adds sample customers to the db
        Division johnDiv = divisionRepository.findById(Long.valueOf(4)).orElse(null);
        Division stewieDiv = divisionRepository.findById(Long.valueOf(38)).orElse(null);
        Division maryDiv = divisionRepository.findById(Long.valueOf(101)).orElse(null);
        Division jackDiv = divisionRepository.findById(Long.valueOf(46)).orElse(null);
        Division janeDiv = divisionRepository.findById(Long.valueOf(101)).orElse(null);

        Customer john = new Customer(Long.valueOf(2), "John", "Cena", "2345 Stockton St", "95205", "(123)555-7890", null, null, johnDiv);
        Customer stewie = new Customer(Long.valueOf(3), "Stewie", "Griffin", "456 Spooner St", "95204", "(123)555-7890", null, null, stewieDiv);
        Customer mary = new Customer(Long.valueOf(4), "Mary", "Jane", "222 Baked Rd", "93933", "(123)555-7890", null, null, maryDiv);
        Customer jack = new Customer(Long.valueOf(5), "Jack", "Smith", "678 Obama Way", "95530", "(123)555-7890", null, null, jackDiv);
        Customer jane = new Customer(Long.valueOf(6), "Jane", "Doe", "568 Manteca Rd", "95209", "(123)555-7890", null, null, janeDiv);

        customerRepository.save(john);
        customerRepository.save(stewie);
        customerRepository.save(mary);
        customerRepository.save(jack);
        customerRepository.save(jane);

    }
}
