
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.config;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.Properties;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import rs.ac.bg.fon.njtioc1.repository.KnjigaRepository;
import rs.ac.bg.fon.njtioc1.service.KnjigaService;
import rs.ac.bg.fon.njtioc1.service.impl.KnjigaServiceImpl;

/**
 *
 * @author ThinkPad
 */
@Configuration
@ComponentScan({"rs.ac.bg.fon.njtioc1"})
public class AppConfig {

    @Bean
    public DataSource getDataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setUrl("jdbc:mysql://localhost:3306/biblioteka_db");
        ds.setUsername("root");
        ds.setPassword("");
        return ds;
    }

    @Bean
    public EntityManagerFactory createEntityManagerFactory() {
        return Persistence.createEntityManagerFactory("rs.ac.bg.fon_NjtIoC1_jar_1.0-SNAPSHOTPU");
    }

    @Bean
    public JdbcTemplate createJDBCTemplate(DataSource ds) {
        return new JdbcTemplate(ds);
    }
    
     @Bean
    public LocalSessionFactoryBean createSessionFactory(DataSource ds) {
        LocalSessionFactoryBean sf = new LocalSessionFactoryBean();
        sf.setDataSource(ds);
        sf.setPackagesToScan("rs.ac.bg.fon.njtioc1.domain");
        Properties props = new Properties();
        props.setProperty("hibernate.dialect",
            "org.hibernate.dialect.MySQLDialect");
        sf.setHibernateProperties(props);
        return sf;
    }

    @Bean("jpaService")
    public KnjigaService getJpaService(@Qualifier("jpa") KnjigaRepository repo) {
        return new KnjigaServiceImpl(repo);
    }

    @Bean("springJDBCService")
    public KnjigaService getSpringJDBCService(@Qualifier("spring-jdbc") KnjigaRepository repo) {
        return new KnjigaServiceImpl(repo);
    }

    @Bean("hibernateService")
    public KnjigaService getHibernateService(@Qualifier("hibernate") KnjigaRepository repo) {
        return new KnjigaServiceImpl(repo);
    }

}
