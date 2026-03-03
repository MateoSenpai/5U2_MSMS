package com.denm.backend.controlador;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.denm.backend.modelo.entidad.Roles;
import com.denm.backend.modelo.entidad.Usuario;
import com.denm.backend.servicio.IRolesServicio;
import com.denm.backend.servicio.IUsuarioServicio;

@RestController
@RequestMapping("/api/v1/registry") // Se cambió la ruta de /api/usuario a /api/v1/registry
@CrossOrigin(origins = "*")
public class UserManagementController {

	@Autowired
	private IUsuarioServicio userService; // Se cambió 'servicio' por 'userService'

	@Autowired
	private IRolesServicio roleService; // Se cambió 'servicioRoles' por 'roleService'

	@GetMapping("/all") // Se añadió un path específico /all
	public List<Usuario> retrieveAllAccounts() {
		return userService.listarUsuario();
	}

	@PostMapping("/create") // Se cambió el path a /create
	public Usuario registerNewAccount(@RequestBody Usuario accountData) {

		// Verificación técnica de privilegios/roles
		if (accountData.getFkIdRol() != null && accountData.getFkIdRol().getIdRol() > 0) {

			Roles existingRol = roleService.editarRoles(accountData.getFkIdRol().getIdRol());

			if (existingRol != null) {
				accountData.setFkIdRol(existingRol);
			} else {
				throw new RuntimeException("Validation Error: Role ID "
						+ accountData.getFkIdRol().getIdRol() + " not found in system.");
			}
		} else {
			throw new RuntimeException("System Error: Assignment of a valid Role is mandatory.");
		}

		return userService.insertarUsuario(accountData);
	}
}