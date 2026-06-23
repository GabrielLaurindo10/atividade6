package com.gabriellaurindo;

import java.time.LocalDate;
import java.util.List;

import com.gabriellaurindo.dao.DAOFactory; // Certifique-se de importar a classe DAOFactory corretamente
import com.gabriellaurindo.dao.DepartmentDAO; // Certifique-se de importar a interface DepartmentDAO corretamente
import com.gabriellaurindo.dao.SellerDAO; // Certifique-se de importar a interface SellerDAO corretamente
import com.gabriellaurindo.entities.Department; // Certifique-se de importar a classe Department corretamente
import com.gabriellaurindo.entities.Seller; // Certifique-se de importar a classe Seller corretamente

public class Main {
    public static void main(String[] args) {
        DepartmentDAO departmentDAO = DAOFactory.createDepartmentDAO();
        SellerDAO sellerDAO = DAOFactory.createSellerDAO();

        // Teste de inserção de departamento
        // Passamos null para o ID, pois ele será gerado automaticamente pelo banco de
        // dados
        Department newDepartment = new Department(null, "Marketing");
        departmentDAO.insert(newDepartment);

        // Teste de consulta de departamentos
        List<Department> departments = departmentDAO.findAll();

        System.out.println("Departamentos encontrados:");
        for (Department dept : departments) {
            System.out.println(dept.getId() + ": " + dept.getName());
        }

        // Teste de inserção de vendedor
        Seller newSeller = new Seller(null, "Maria Oliveira", "maria.oliveira@example.com",
                LocalDate.parse("1990-05-15"), 5000.0, departments.getLast()); // Associando o vendedor ao último departamento inserido (Marketing)
        sellerDAO.insert(newSeller);

        // Teste de consulta de vendedores
        List<Seller> sellers = sellerDAO.findAll();

        System.out.println("Vendedores encontrados:");
        for (Seller seller : sellers) {
            System.out.println(seller.getId() + ": " + seller.getName());
        }
    }
}