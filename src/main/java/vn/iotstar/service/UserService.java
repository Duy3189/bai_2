package vn.iotstar.service;
import vn.iotstar.model.User;

public interface UserService {
    User login(String username, String password);
    boolean register(String username, String password, String email, String fullname, String phone);
    boolean checkExistEmail(String email);
    boolean checkExistUsername(String username);
    boolean checkExistPhone(String phone);
    void insert(User user);
    boolean updatePassword(String email, String newPassword);
}
