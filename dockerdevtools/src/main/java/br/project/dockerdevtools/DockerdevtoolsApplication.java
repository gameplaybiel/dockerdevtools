package br.project.dockerdevtools;

import br.project.dockerdevtools.entity.UserEntity;
import br.project.dockerdevtools.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DockerdevtoolsApplication implements CommandLineRunner {
	public static void main(String[] args) {
		SpringApplication.run(DockerdevtoolsApplication.class, args);
	}

    @Autowired
    private UserRepository repository;

    @Override
    public void run(String... args) throws Exception {
        repository.save(new UserEntity("Gabriel"));
        repository.save(new UserEntity("José"));
        repository.save(new UserEntity("Matheus"));
    }
}
