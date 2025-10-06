package com.ra.session11ex12.repository;

import com.ra.session11ex12.model.entity.User;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public class UserRepository {
    @Autowired
    private SessionFactory sessionFactory;
    public void save(User user) {
        sessionFactory.getCurrentSession().save(user);
    }
    public User findUserByUsername(String userName) {
return sessionFactory.getCurrentSession()
        .createQuery("FROM User WHERE username=:u",User.class)
        .setParameter("u",userName)
        .uniqueResult();
    }
    public List<User> findAll() {
        return sessionFactory.getCurrentSession().createQuery("FROM User",User.class).list();
    }
    public User login(String username, String password) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM User WHERE username = :u AND password = :p", User.class)
                .setParameter("u", username)
                .setParameter("p", password)
                .uniqueResult();
    }
}
