package in.sekharit.repos;

import in.sekharit.entities.UserMasterEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;


public interface UserMasterRepo extends CrudRepository<UserMasterEntity, Integer> {

    List<UserMasterEntity> findByCity(String city);
    
    List<UserMasterEntity> findByAgeGreaterThan(Integer ageIsGreaterThan);

    List<UserMasterEntity> findByGender(String gender);
    
    List<UserMasterEntity> findByGenderAndCityEndsWith(String gender, String city);

    @Query("select email from UserMasterEntity where city = :city")
    List<String> getIndiansEmails(String city);

    @Query("from UserMasterEntity")
    List<UserMasterEntity> getAllUsers();

    @Query(value =  "select * from user_master", nativeQuery = true)
    List<UserMasterEntity> getAllUsersSQL();

    @Query("update UserMasterEntity set age = :age where id = :userId")
    @Transactional
    @Modifying
    public void updateAgeById(int age, int userId);

    @Query("delete from UserMasterEntity where id = :uid")
    @Transactional
    @Modifying
    public void deleteUserById(int uid);
}
