package co.egen.somch.opd.config.persistance_config;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;
import java.util.List;

@NoRepositoryBean
public interface BaseRepository<T, ID extends Serializable> extends JpaRepository<T, ID> {

   public List<T> findBy(String param, String val);

   public List<T> findByContain(String param, String val);

}