package EjercicioPractico2_StephanniaRG.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EjercicioPractico2StephanniaRgApplication {

	public static void main(String[] args) {
		SpringApplication.run(EjercicioPractico2StephanniaRgApplication.class, args);
	}

}


/*

ESTE SCRIPT ES NECESARIO PARA EL DE SEGURIDAD DE SPRING
USE plataforma;

UPDATE usuario SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeG3vJ.Ykzcf0eTqP6lG6gBp3cLd2t1Xa' WHERE email = 'c.ramirez@correo.com';
UPDATE usuario SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeG3vJ.Ykzcf0eTqP6lG6gBp3cLd2t1Xa' WHERE email = 'ana.soto@correo.com';
UPDATE usuario SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeG3vJ.Ykzcf0eTqP6lG6gBp3cLd2t1Xa' WHERE email = 'l.fernandez@correo.com';
*/