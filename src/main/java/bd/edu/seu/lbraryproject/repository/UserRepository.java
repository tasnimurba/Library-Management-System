package bd.edu.seu.lbraryproject.repository;

import bd.edu.seu.lbraryproject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
    public interface UserRepository extends JpaRepository<User,Integer> {

        User findByEmailAndPass(String email, String pass); //login er shmy
        boolean existsByEmail(String email);  //reg er shmy
        List<User> findByRole(String role); // For finding all members
        //User findByName(String name);
        Optional<User> findByName(String name);
    }

