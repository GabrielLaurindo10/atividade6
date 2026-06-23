package com.gabriellaurindo;

import com.gabriellaurindo.entities.Department;
import com.gabriellaurindo.entities.Seller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        
        Department d1 = new Department(1, "Vendas");

        Seller s1 = new Seller(
                1,
                "João Silva",
                "joao.silva@email.com",
                LocalDate.of(1990, 5, 15),
                5000.0,
                d1
        );

        System.out.println("Departamento: " + s1.getDepartment().getName());

        System.out.printf(
                "Vendedor: %s, Email: %s%nData de Nascimento: %s, Salário Base: %.2f%n",
                s1.getName(),
                s1.getEmail(),
                s1.getBirthDate(),
                s1.getBaseSalary()
        );
    }
}