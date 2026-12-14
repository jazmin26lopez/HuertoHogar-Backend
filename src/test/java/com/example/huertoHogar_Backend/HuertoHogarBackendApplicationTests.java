package com.example.huertoHogar_Backend;

import com.example.huertoHogar_Backend.usuario.UsuarioRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import javax.sql.DataSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Levanta la aplicacion completa con el perfil "test" (src/test/resources/application-test.properties):
// usa la base de datos H2 en memoria, por eso no necesita Oracle encendido.
@SpringBootTest
@ActiveProfiles("test")
class HuertoHogarBackendApplicationTests {

	@Autowired
	private DataSource dataSource;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Test
	void contextLoads() throws Exception {
		// la aplicacion arranco conectada a H2, no a Oracle
		try (var conexion = dataSource.getConnection()) {
			assertTrue(conexion.getMetaData().getURL().startsWith("jdbc:h2:mem:"));
		}

		// al arrancar se crean los 3 usuarios de demostracion (UsuariosDemo)
		assertEquals(3, usuarioRepository.count());
	}

}
