package br.project.dockerdevtools.repository;

import br.project.dockerdevtools.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
