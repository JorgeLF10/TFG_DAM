package com.tfg.truefit.backend.BOImpl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tfg.truefit.backend.DTO.EjercicioRequestDTO;
import com.tfg.truefit.backend.DTO.EstudioMitoRequestDTO;
import com.tfg.truefit.backend.DTO.MitoRequestDTO;
import com.tfg.truefit.backend.dao.EjercicioDAO;
import com.tfg.truefit.backend.dao.EstudioCientificoDAO;
import com.tfg.truefit.backend.dao.MitoDAO;
import com.tfg.truefit.backend.dao.MitoGuardadoDAO;
import com.tfg.truefit.backend.entity.EstudioCientifico;
import com.tfg.truefit.backend.entity.Mito;
import com.tfg.truefit.backend.enums.Evidencia;
import com.tfg.truefit.backend.enums.Resultado;
import com.tfg.truefit.backend.enums.Veredicto;
import com.tfg.truefit.backend.exception.PeticionInvalidaException;
import com.tfg.truefit.backend.exception.RecursoNoEncontradoException;
import com.tfg.truefit.backend.mapper.EjercicioMapper;
import com.tfg.truefit.backend.mapper.MitoMapper;

@ExtendWith(MockitoExtension.class)
class ContenidoAdminBOImplTest {

	@Mock
	private MitoDAO mitoDAO;

	@Mock
	private EjercicioDAO ejercicioDAO;

	@Mock
	private EstudioCientificoDAO estudioDAO;

	@Mock
	private MitoGuardadoDAO mitoGuardadoDAO;

	@Mock
	private MitoMapper mitoMapper;

	@Mock
	private EjercicioMapper ejercicioMapper;

	@InjectMocks
	private ContenidoAdminBOImpl contenidoBO;

	// --------- Mitos --------

	@Test
	void mitoSinEstudiosSeRechaza() {
		MitoRequestDTO p = mitoValido(List.of());

		assertThatThrownBy(() -> contenidoBO.crearMito(p)).isInstanceOf(PeticionInvalidaException.class)
				.hasMessageContaining("al menos un estudio");
		verify(mitoDAO, never()).save(any());
	}

	@Test
	void mitoConEstudioRepetidoSeRechaza() {
		when(estudioDAO.findById(1L)).thenReturn(Optional.of(new EstudioCientifico()));
		MitoRequestDTO p = mitoValido(List.of(estudio(1L, Resultado.APOYA), estudio(1L, Resultado.NEUTRAL)));

		assertThatThrownBy(() -> contenidoBO.crearMito(p)).isInstanceOf(PeticionInvalidaException.class)
				.hasMessageContaining("repetido");
	}

	@Test
	void mitoConEstudioInexistenteSeRechaza() {
		when(estudioDAO.findById(99L)).thenReturn(Optional.empty());
		MitoRequestDTO p = mitoValido(List.of(estudio(99L, Resultado.APOYA)));

		assertThatThrownBy(() -> contenidoBO.crearMito(p)).isInstanceOf(PeticionInvalidaException.class)
				.hasMessageContaining("99");
	}

	@Test
	void mitoValidoSeGuardaConSusEstudios() {
		when(estudioDAO.findById(1L)).thenReturn(Optional.of(new EstudioCientifico()));
		when(mitoDAO.save(any(Mito.class))).thenAnswer(i -> i.getArgument(0));
		MitoRequestDTO p = mitoValido(List.of(estudio(1L, Resultado.APOYA)));
		p.setQuestion("  ¿Pregunta de prueba?  ");

		contenidoBO.crearMito(p);

		ArgumentCaptor<Mito> guardado = ArgumentCaptor.forClass(Mito.class);
		verify(mitoDAO).save(guardado.capture());
		Mito mito = guardado.getValue();
		assertThat(mito.getPregunta()).isEqualTo("¿Pregunta de prueba?");
		assertThat(mito.getFechaRevision()).isNotNull();
		assertThat(mito.getEstudios()).hasSize(1);
		assertThat(mito.getEstudios().get(0).getResultado()).isEqualTo(Resultado.APOYA);
	}

	@Test
	void borrarMitoInexistenteDa404() {
		when(mitoDAO.existsById(7L)).thenReturn(false);

		assertThatThrownBy(() -> contenidoBO.borrarMito(7L)).isInstanceOf(RecursoNoEncontradoException.class);
		verify(mitoGuardadoDAO, never()).borrarPorMito(any());
	}

	@Test
	void borrarMitoLimpiaLosGuardadosAntes() {
		when(mitoDAO.existsById(5L)).thenReturn(true);
		when(mitoDAO.findById(5L)).thenReturn(Optional.of(new Mito()));

		contenidoBO.borrarMito(5L);

		verify(mitoGuardadoDAO).borrarPorMito(5L);
		verify(mitoDAO).delete(any(Mito.class));
	}

	// -------- Ejercicios ----------

	@Test
	void ejercicioConNombreDuplicadoSeRechaza() {
		when(ejercicioDAO.existsByNombreIgnoreCase("Remo")).thenReturn(true);
		EjercicioRequestDTO p = new EjercicioRequestDTO();
		p.setName("Remo");

		assertThatThrownBy(() -> contenidoBO.crearEjercicio(p)).isInstanceOf(PeticionInvalidaException.class)
				.hasMessageContaining("Ya existe");
		verify(ejercicioDAO, never()).saveAndFlush(any());
	}

	@Test
	void ejercicioSinNombreSeRechaza() {
		EjercicioRequestDTO p = new EjercicioRequestDTO();
		p.setName("  ");

		assertThatThrownBy(() -> contenidoBO.crearEjercicio(p)).isInstanceOf(PeticionInvalidaException.class)
				.hasMessageContaining("nombre");
	}

	// ---------- Utilidades --------

	private MitoRequestDTO mitoValido(List<EstudioMitoRequestDTO> estudios) {
		MitoRequestDTO p = new MitoRequestDTO();
		p.setQuestion("¿Pregunta?");
		p.setVerdict(Veredicto.FALSO);
		p.setEvidence(Evidencia.MEDIA);
		p.setSummary("Resumen");
		p.setCategory("Entrenamiento");
		p.setStudies(estudios);
		return p;
	}

	private EstudioMitoRequestDTO estudio(Long id, Resultado resultado) {
		EstudioMitoRequestDTO e = new EstudioMitoRequestDTO();
		e.setStudyId(id);
		e.setResult(resultado);
		return e;
	}
}