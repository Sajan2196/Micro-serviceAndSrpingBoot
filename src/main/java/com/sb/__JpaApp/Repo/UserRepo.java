package com.sb.__JpaApp.Repo;

import com.sb.__JpaApp.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
//public interface UserRepo extends CrudRepository<User, Integer> {

//    public List<User> findByage(Integer age);
//    public List<User> findBycuontry(String cuontry);
//    public List<User> findBycuontryIn(List<String> cuontres);

//    @Query(value = "select * from indians_players.user" , nativeQuery = true)
//    public List<User> getAllUsersSQL();
//
//    @Query(value = "from User")
//    public List<User> getAllUsersHl();

//    @Query(value = "from User where cuontry=:cname")
//    public List<User> getAllUserByCuontry(String cname);

//    @Query(value = "from User where cuontry=:cname and age=:age")
//    public List<User> getAllUserByCuontryAndAge(String cname, Integer age);
}
