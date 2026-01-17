package com.abhishek.springSecurityApp.restController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankRestController {

    @GetMapping("/login")
    public String Welcome() {
        return "welcome to SBI Bank......!!";
    }

    @GetMapping("/transfer")
    public String Transfer() {
        return "Funds Transfer Initiated.....!!";
    }

    @GetMapping("/balance")
    public String CheckBalance() {
        return "your available balance is 4000";
    }

    @GetMapping("/about")
    public String About() {
        return "SBI bank is initiated by RBI";
    }

}