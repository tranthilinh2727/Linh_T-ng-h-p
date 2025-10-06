package com.ra.session11ex12.config;

import com.cloudinary.Cloudinary;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.validation.Validator;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import javax.sql.DataSource;
import java.io.IOException;
import java.util.Map;
import java.util.Properties;

// Khai báo đây là class cấu hình cho Spring
@Configuration

// Cho phép Spring quản lý giao dịch (transaction)
@EnableTransactionManagement

// Quét các component (Controller, Service...) trong package chỉ định
@ComponentScan(basePackages = "com.ra.session11ex12")
public class AppConfig {

    // 🌿 1. Cấu hình ViewResolver để Spring biết nơi chứa file JSP
    @Bean
    public ViewResolver viewResolver() {
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        // Đường dẫn đến thư mục chứa JSP
        viewResolver.setPrefix("/WEB-INF/views/");
        // Đuôi file JSP
        viewResolver.setSuffix(".jsp");
        return viewResolver;
    }

    // 🌿 2. Cấu hình kết nối đến MySQL
    @Bean
    public DataSource dataSource(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        // Tên driver JDBC
        dataSource.setDriverClassName("com.mysql.jdbc.Driver");
        // URL kết nối đến database
        dataSource.setUrl("jdbc:mysql://127.0.0.1:3306/session11ex12?createDatabaseIfNotExist=true&useSSL=false");
        // Tài khoản và mật khẩu
        dataSource.setUsername("root");
        dataSource.setPassword("1234");
        return dataSource;
    }

    // 🌿 3. Cấu hình SessionFactory để Hibernate quản lý entity
    @Bean
    public SessionFactory sessionFactory(){
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        // Gắn DataSource đã cấu hình ở trên
        sessionFactory.setDataSource(dataSource());
        // Quét các class entity trong package
        sessionFactory.setPackagesToScan("com.ra.session11ex12");

        // Cấu hình Hibernate
        Properties hibernateProperties = new Properties();
        hibernateProperties.put("hibernate.dialect", "org.hibernate.dialect.MySQL5Dialect"); // Dialect cho MySQL
        hibernateProperties.put("hibernate.hbm2ddl.auto", "update"); // Tự động cập nhật bảng
        hibernateProperties.put("hibernate.show_sql", "true"); // Hiện SQL ra console
        hibernateProperties.put("hibernate.format_sql", "true"); // Format SQL cho dễ đọc
        sessionFactory.setHibernateProperties(hibernateProperties);

        // Khởi tạo bean
        try {
            sessionFactory.afterPropertiesSet();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Trả về đối tượng SessionFactory
        return sessionFactory.getObject();
    }

    // 🌿 4. Cấu hình TransactionManager để quản lý giao dịch Hibernate
    @Bean
    public HibernateTransactionManager transactionManager() {
        HibernateTransactionManager hibernateTransactionManager = new HibernateTransactionManager();
        // Gắn SessionFactory đã cấu hình
        hibernateTransactionManager.setSessionFactory(sessionFactory());
        return hibernateTransactionManager;
    }

    // 🌿 5. Cấu hình Cloudinary để upload ảnh lên cloud
    @Bean
    public Cloudinary cloudinary(){
        // Tạo map chứa thông tin cấu hình Cloudinary
        Map<String , String> config = ObjectUtils.asMap(
                "cloud_name", "dubrp0g8y",
                "api_key", "857891378375941",
                "api_secret", "_RlYgghmtAvolHaX_pE8JaUTxik"
        );
        // Trả về bean Cloudinary
        return new Cloudinary(config);
    }

    // 🌿 6. Cấu hình bộ xử lý file upload
    @Bean
    public CommonsMultipartResolver multipartResolver() {
        CommonsMultipartResolver resolver = new CommonsMultipartResolver();
        // Đặt encoding mặc định là UTF-8
        resolver.setDefaultEncoding("UTF-8");
        // Giới hạn kích thước file upload là 5MB
        resolver.setMaxUploadSize(5 * 1024 * 1024);
        return resolver;
    }
    // 7. Cấu hình validator
    public Validator validator() {
        return new LocalValidatorFactoryBean();
    }
}
