package kz.main.students_app.repository;

import kz.main.students_app.model.Permission;
import kz.main.students_app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Integer> {

}
