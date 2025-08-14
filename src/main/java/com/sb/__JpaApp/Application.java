package com.sb.__JpaApp;

import com.sb.__JpaApp.Model.User;
import com.sb.__JpaApp.Repo.UserRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		UserRepo userRepo = context.getBean(UserRepo.class);

//		List<User> allU = userRepo.findAll();
//		allU.forEach(user -> System.out.println(user));


		//sorting.
//		List<User> allUsers = userRepo.findAll(Sort.by(Sort.Direction.ASC, "age"));
//		allUsers.forEach(user -> System.out.println(user));


        //pagination
//		int pageNo = 0;
//		int size = 2;

//		PageRequest pageRequest = PageRequest.of(pageNo, size);
//		Page page = userRepo.findAll(pageRequest);
//		List<User> pages = page.getContent();
//		pages.forEach(user -> System.out.println(user));
//
//		int totalpages = page.getTotalPages();
//		System.out.println("total pages is " + totalpages);

		//example
		User entity = new User();

		entity.setCuontry("India"); // set it if required
		entity.setAge(24); //set it if required

		Example<User> example = Example.of(entity);
		List<User> users = userRepo.findAll(example);

		users.forEach(user -> System.out.println(user));














//		User u1 = new User(4, "sourabh", 28, "India");

//		userRepo.save(u1);

//		User u2 = new User(5, "ajit", 23, "India");
//		User u3 = new User(6, "irfan", 24, "India");

//		userRepo.saveAll(Arrays.asList(u2,u3));

//		Optional<User> findById = userRepo.findById(5);
//		if(findById.isPresent()) {
//			System.out.println(findById.get());
//		}


//		Iterable<User> getbyids = userRepo.findAllById(Arrays.asList(2,4,5));
//		getbyids.forEach(user -> System.out.println(user));

//		Iterable<User> getAllUsers = userRepo.findAll();
//		getAllUsers.forEach(user -> System.out.println(user));

//		long counts = userRepo.count();
//		System.out.println("total count is " + counts);
//
//		boolean exists = userRepo.existsById(4);
//		System.out.println("this is prasent " + exists);

//		userRepo.deleteById(6);
//		System.out.println("User deleted successfully!");

//		findby methods
//		List<User> findbycontry = userRepo.findByage(24);
//		findbycontry.forEach(user ->
//				System.out.println(user));

//		List<User> findbyc = userRepo.findBycuontry("India");
//		findbyc.forEach(user -> System.out.println(user));

//		List<User> lissts= userRepo.findBycuontryIn(Arrays.asList("India" , "england"));
//		lissts.forEach(user -> System.out.println(user));

//		List<User> alldata = userRepo.getAllUsersHl();
//		alldata.forEach(user -> System.out.println(user));
//
//		List<User> alldatas = userRepo.getAllUsersSQL();
//		alldatas.forEach(user -> System.out.println(user));


//		List<User> alldatas = userRepo.getAllUserByCuontry("India");
//		alldatas.forEach(user -> System.out.println(user));


//		List<User> alldatas = userRepo.getAllUserByCuontryAndAge("India" ,24);
//		alldatas.forEach(user -> System.out.println(user));

	}
}
