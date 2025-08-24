package co.com.scaffoldpractice.model.user.gateways;

import co.com.scaffoldpractice.model.user.User;

import java.util.List;

public interface UserRepository {
    void saveUser(User user);

    List<User> getAllUsers();

    User getUserByIdNumber(Long id);

    User editUser(User user);

    void deleteUser(Long idNumber);
}
