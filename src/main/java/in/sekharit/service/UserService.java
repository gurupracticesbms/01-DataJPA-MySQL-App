package in.sekharit.service;

import in.sekharit.entities.UserMasterEntity;
import in.sekharit.repos.UserMasterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserMasterRepo userMasterRepo;

    public void saveUser() {
        UserMasterEntity entity = new UserMasterEntity();
        entity.setId(104);
        entity.setName("Raina");
        entity.setEmail("Raina@gmail");
        entity.setCity("India");
        entity.setAge(37);
        entity.setGender("Male");
        //UPSERT method
        userMasterRepo.save(entity);

        System.out.println("Done..........");
    }

    public void saveUsers() {
        UserMasterEntity entity = new UserMasterEntity();
        entity.setId(201);
        entity.setName("Raina1");
        entity.setEmail("Raina1@gmail");
        entity.setCity("India1");
        entity.setAge(37);
        entity.setGender("Male");

        UserMasterEntity entity1 = new UserMasterEntity();
        entity1.setId(202);
        entity1.setName("Raina2");
        entity1.setEmail("Raina2@gmail");
        entity1.setCity("India2");
        entity1.setAge(38);
        entity1.setGender("FMale");
        List<UserMasterEntity> list = Arrays.asList(entity,entity1);
        //UPSERT method
        userMasterRepo.saveAll(list);

        System.out.println("Done..........");
    }
    
    public void getUser() {
        Optional<UserMasterEntity> findById = userMasterRepo.findById(201);
        findById.ifPresent(userMasterEntity -> System.out.println("Find By ID " + userMasterEntity));
    }

    public void getUsers() {
        List<Integer> list = Arrays.asList(101, 102, 201, 202);
        Iterable<UserMasterEntity> allById = userMasterRepo.findAll();
        allById.forEach(System.out::println);
    }

    public void deleteUser() {
        userMasterRepo.deleteById(202);
    }

    public void deleteAllUserById() {
        userMasterRepo.deleteAllById(Arrays.asList(202,201,101,100));
    }

    public void test() {
        System.out.println("Total Record available in DB : "+userMasterRepo.count());
        System.out.println("Record available in DB : "+userMasterRepo.existsById(101));
    }

    public void testFindByMethods() {
        List<UserMasterEntity> cityList = userMasterRepo.findByCity("INDIA");
        cityList.forEach(System.out::println);

        List<UserMasterEntity> byAgeGreaterThan = userMasterRepo.findByAgeGreaterThan(50);
        byAgeGreaterThan.forEach(System.out::println);

        List<UserMasterEntity> maleGender = userMasterRepo.findByGender("Male");
        maleGender.forEach(System.out::println);

        List<UserMasterEntity> byGenderAndCityEndsWith = userMasterRepo.findByGenderAndCityEndsWith("Male", "a");
        byGenderAndCityEndsWith.forEach(System.out::println);
    }

    public void testCustomQueries() {
        /*List<String> emails = userMasterRepo.getIndiansEmails("India");
        emails.forEach(System.out::println);
        List<UserMasterEntity> allUsers = userMasterRepo.getAllUsers();
        allUsers.forEach(System.out::println);

        List<UserMasterEntity> allUsersSQL = userMasterRepo.getAllUsersSQL();
        allUsersSQL.forEach(System.out::println);*/

        //userMasterRepo.updateAgeById(32,201);
        userMasterRepo.deleteUserById(201);
    }
}
