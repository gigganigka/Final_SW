package restApi.api.repository;

import restApi.api.entity.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAccessRepository extends JpaRepository<UserModel, Long> {
        UserModel findByEmail(String email);
    }

