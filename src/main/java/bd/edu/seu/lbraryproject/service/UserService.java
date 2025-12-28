package bd.edu.seu.lbraryproject.service;

import bd.edu.seu.lbraryproject.model.User;
import bd.edu.seu.lbraryproject.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {


        private final UserRepository userRepository;

        public UserService(UserRepository userRepository) {
            this.userRepository = userRepository;
            createLibrarian(); // Create librarian account if not exists
        }


//libraian + memeber er email ta exist kore nki reg er shmy
     public boolean existsByEmail(String email)  //ei existByEmail just method er naam
     {
        return userRepository.existsByEmail(email);  //ei existByEmail ashe repo theke
     }



//librarian create er jeta fixed kore deya
//direct libraraian er email pass exist diye dawa
    private void createLibrarian() {
            // Check if librarian exists
            if(!userRepository.existsByEmail("librarian@library.com")) {
                User librarian = new User();
                librarian.setId(1);
                librarian.setName("Urba");
                librarian.setEmail("urba124@library.com");
                librarian.setPass("admin123"); // In production, store hashed password
                librarian.setRole("LIBRARIAN");
                userRepository.save(librarian);
            }
        }


//memeber create er jeta user reg korbe and oita databasee e save hobe then loin krte parbe oi acc diye
        public User createMember(User user) {
            user.setRole("MEMBER");
            return userRepository.save(user);
        }


//login korar shomoy find korbe  j email pass ta ase nki database e(reg kora ase nki)
        public User authenticate(String email, String password) {
            return userRepository.findByEmailAndPass(email, password);
        }


//member nki librarian
        public List<User> getAllMembers() {
            return userRepository.findByRole("MEMBER");
        }
    // Find user by name
    public User findByName(String name) {
        Optional<User> user = userRepository.findByName(name);
        return user.orElse(null);  // Return null if the user doesn't exist
    }



}

