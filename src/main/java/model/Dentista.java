package model;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


	
	@Entity
	@Table (name = "tbl_dentista")
	@Getter
	@Setter
	@DynamicInsert
	@AllArgsConstructor
	@NoArgsConstructor
	
	public class Dentista {
		
		@Id
		@GeneratedValue (strategy = GenerationType.IDENTITY)
		@Column (name = "id_dentista")
		private Integer idDentista; 
		
		@Column (name = "cop")
		private String cop;	
		
		@Column (name = "nombre_completo")
		private String nombreCompleto;	
		
		@Column (name = "fecha_inicio_contrato")
		private LocalDate fechaInicio;
		
		@Column (name = "turno")
		private String turno;
		
		@Column (name = "correo")
		private String correo;
		
		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn (name = "id_especialidad")
		private Especialidad especialidad;
		
		@Override
		public String toString() {
		    return nombreCompleto; 
		}
	
	

}
