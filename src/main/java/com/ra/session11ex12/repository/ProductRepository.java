package com.ra.session11ex12.repository;

import com.ra.session11ex12.model.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.hibernate.SessionFactory;

import javax.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public class ProductRepository {
    @Autowired
    private SessionFactory sessionFactory;
    public void save(Product product) {
        sessionFactory.getCurrentSession().saveOrUpdate(product);
    }
    public Product findById(Long id) {
        return sessionFactory.getCurrentSession().get(Product.class, id);
    }
    public List<Product> findAll() {
        return sessionFactory.getCurrentSession().createQuery("from Product",Product.class).list();
    }
    public void delete(Long id) {
        Product p = findById(id);
        if (p != null) {
            sessionFactory.getCurrentSession().delete(p);
        }
    }

}
