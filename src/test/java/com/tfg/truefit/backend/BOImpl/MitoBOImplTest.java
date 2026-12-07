package com.tfg.truefit.backend.BOImpl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tfg.truefit.backend.DTO.MitoDTO;
import com.tfg.truefit.backend.dao.MitoDAO;
import com.tfg.truefit.backend.entity.Mito;
import com.tfg.truefit.backend.mapper.MitoMapper;

@ExtendWith(MockitoExtension.class)
class MitoBOImplTest {

	@Mock
	private MitoDAO mitoDAO;

	@Mock
	private MitoMapper mitoMapper;

	@InjectMocks
	private MitoBOImpl mitoBO;

	private Mito proteina;
	private Mito series;

	@BeforeEach
	void preparar() {
		proteina = mito("¿Hay que tomar proteína justo después de entrenar?",
				"La ventana anabólica es más amplia de lo que se creía.", "Nutrición");
		series = mito("¿Más series significa más músculo?", "Hasta cierto punto, sí.", "Entrenamiento");
	}

	@Test
	void buscaIgnorandoTildesYMayusculas() {
		when(mitoDAO.findAllByOrderByFechaRevisionDesc()).thenReturn(List.of(proteina, series));

		List<MitoDTO> resultado = mitoBO.buscar("PROTEINA");

		assertThat(resultado).hasSize(1);
		verify(mitoMapper).toDTO(proteina);
		verify(mitoMapper, never()).toDTO(series);
	}

	@Test
	void exigeQueCoincidanTodosLosTerminos() {
		when(mitoDAO.findAllByOrderByFechaRevisionDesc()).thenReturn(List.of(proteina, series));

		List<MitoDTO> resultado = mitoBO.buscar("nutricion entrenar");

		assertThat(resultado).hasSize(1);
		verify(mitoMapper).toDTO(proteina);
	}

	@Test
	void sinCoincidenciasDevuelveListaVacia() {
		when(mitoDAO.findAllByOrderByFechaRevisionDesc()).thenReturn(List.of(proteina, series));

		assertThat(mitoBO.buscar("creatina")).isEmpty();
	}

	@Test
	void textoEnBlancoNoConsultaLaBaseDeDatos() {
		assertThat(mitoBO.buscar("   ")).isEmpty();
		verify(mitoDAO, never()).findAllByOrderByFechaRevisionDesc();
	}

	private Mito mito(String pregunta, String resumen, String categoria) {
		Mito m = new Mito();
		m.setPregunta(pregunta);
		m.setResumen(resumen);
		m.setCategoria(categoria);
		return m;
	}
}