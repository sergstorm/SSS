package com.example.SSS.repos;

import com.example.SSS.domain.Message;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface MessageRepo extends CrudRepository<Message,Long>
{
   List<Message> findByTeg(String teg);
}

