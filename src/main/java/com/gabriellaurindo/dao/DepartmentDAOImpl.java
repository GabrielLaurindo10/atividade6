package com.gabriellaurindo.dao;

import com.gabriellaurindo.entities.Department;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAOImpl implements DepartmentDAO {

    private Connection conn;

    public DepartmentDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Department> findAll() {

        List<Department> departments = new ArrayList<>();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM department")) {

            while (rs.next()) {

                Department department = new Department();

                department.setId(rs.getInt("id"));
                department.setName(rs.getString("name"));

                departments.add(department);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar departamentos:");
            e.printStackTrace();
        }

        return departments;
    }

    @Override
    public Department findById(Integer id) {

        try (PreparedStatement pstmt =
                     conn.prepareStatement(
                             "SELECT * FROM department WHERE id = ?")) {

            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                Department department = new Department();

                department.setId(rs.getInt("id"));
                department.setName(rs.getString("name"));

                return department;
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar departamento:");
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void insert(Department department) {

        try (PreparedStatement pstmt =
                     conn.prepareStatement(
                             "INSERT INTO department (name) VALUES (?)")) {

            pstmt.setString(1, department.getName());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Departamento inserido com sucesso!");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir departamento:");
            e.printStackTrace();
        }
    }

    @Override
    public void update(Department department) {

        try (PreparedStatement pstmt =
                     conn.prepareStatement(
                             "UPDATE department SET name = ? WHERE id = ?")) {

            pstmt.setString(1, department.getName());
            pstmt.setInt(2, department.getId());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Departamento atualizado com sucesso!");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar departamento:");
            e.printStackTrace();
        }
    }

    @Override
    public void deleteById(Integer id) {

        try (PreparedStatement pstmt =
                     conn.prepareStatement(
                             "DELETE FROM department WHERE id = ?")) {

            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Departamento excluído com sucesso!");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao excluir departamento:");
            e.printStackTrace();
        }
    }
}