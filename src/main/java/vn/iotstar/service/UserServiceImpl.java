package vn.iotstar.service;

import vn.iotstar.dao.UserDao;
import vn.iotstar.dao.UserDaoImpl;
import vn.iotstar.model.User;

public class UserServiceImpl implements UserService {

    private UserDao userDao = new UserDaoImpl();

    @Override
    public User login(String username, String password) {
        User user = this.get(username);
        if(user != null && password.equals(user.getPassWord())) {
            return user;
        }
        return null;
    }

    @Override
    public boolean register(String username, String password, String email, String fullname, String phone) {
        if(userDao.checkExistUsername(username) || userDao.checkExistEmail(email)) return false;
        java.sql.Date date = new java.sql.Date(System.currentTimeMillis());
        userDao.insert(new User(email, username, fullname, password, null, 5, phone, date));
        return true;
    }

    @Override
    public boolean checkExistEmail(String email) {
        return userDao.checkExistEmail(email);  // đúng mapping
    }

    @Override
    public boolean checkExistUsername(String username) {
        return userDao.checkExistUsername(username);  // đúng mapping
    }

    @Override
    public boolean checkExistPhone(String phone) {
        return userDao.checkExistPhone(phone);  // đúng mapping
    }

    @Override
    public void insert(User user) {
        userDao.insert(user);
    }

    // thêm hàm get để login
    public User get(String username) {
        return userDao.get(username);
    }

    @Override
    public boolean updatePassword(String email, String newPassword) {
        return userDao.updatePasswordByEmail(email, newPassword);
    }
}
