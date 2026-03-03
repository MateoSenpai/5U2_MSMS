package com.denm.backend.modelo.entidad;

import java.io.Serializable;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column; // Asegúrate de tener este import
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Usuario implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	private int idUsuario;

	@Column(name = "nombre_usuario")
	private String nombreUsuario;

	@Column(name = "apellidos_usuario")
	private String apellidosUsuario;

	@Column(name = "email_usuario")
	private String emailUsuario;

	@Column(name = "user_usuario")
	private String userUsuario;

	@Column(name = "pass_usuario")
	private String passUsuario;

	private String estado;

	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "fk_id_rol") // Coincide con tu FK en pgAdmin
	private Roles fkIdRol;
}