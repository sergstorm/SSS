//package com.example.SSS.config;
//
//import com.example.SSS.domain.Message;
//import com.example.SSS.repos.MessageRepo;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.Optional;
//
//@Configuration
//public class mesConfig {
//
//    @Bean
//    public MessageRepo myRepository() {
//        return new MessageRepo() {
//            @Override
//            public <S extends Message> S save(S entity) {
//                return null;
//            }
//
//            @Override
//            public <S extends Message> Iterable<S> saveAll(Iterable<S> entities) {
//                return null;
//            }
//
//            @Override
//            public Optional<Message> findById(Long aLong) {
//                return Optional.empty();
//            }
//
//            @Override
//            public boolean existsById(Long aLong) {
//                return false;
//            }
//
//            @Override
//            public Iterable<Message> findAll() {
//                return null;
//            }
//
//            @Override
//            public Iterable<Message> findAllById(Iterable<Long> longs) {
//                return null;
//            }
//
//            @Override
//            public long count() {
//                return 0;
//            }
//
//            @Override
//            public void deleteById(Long aLong) {
//
//            }
//
//            @Override
//            public void delete(Message entity) {
//
//            }
//
//            @Override
//            public void deleteAllById(Iterable<? extends Long> longs) {
//
//            }
//
//            @Override
//            public void deleteAll(Iterable<? extends Message> entities) {
//
//            }
//
//            @Override
//            public void deleteAll() {
//
//            }
//        };
//    }
//}