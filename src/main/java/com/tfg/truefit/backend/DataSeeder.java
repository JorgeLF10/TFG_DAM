package com.tfg.truefit.backend;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.tfg.truefit.backend.BO.EstudioImportBO;
import com.tfg.truefit.backend.dao.EjercicioDAO;
import com.tfg.truefit.backend.dao.MitoDAO;
import com.tfg.truefit.backend.entity.Ejercicio;
import com.tfg.truefit.backend.entity.EstudioCientifico;
import com.tfg.truefit.backend.entity.Mito;
import com.tfg.truefit.backend.enums.Evidencia;
import com.tfg.truefit.backend.enums.Resultado;
import com.tfg.truefit.backend.enums.Veredicto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final MitoDAO mitoDAO;
    private final EjercicioDAO ejercicioDAO;
    private final EstudioImportBO estudioImport;

    @Override
    public void run(String... args) {
        if (mitoDAO.count() > 0 || ejercicioDAO.count() > 0) {
            return;
        }

        EstudioCientifico timing;
        EstudioCientifico volumen;
        EstudioCientifico carga;
        EstudioCientifico proteina;
        try {
            timing = estudioImport.importarPorDoi("10.1186/1550-2783-10-53",
                    "Meta-regresión de ensayos aleatorizados. Al controlar la proteína total, el momento de la toma no mejora de forma significativa ni la fuerza ni la hipertrofia; el mejor predictor es la ingesta total.");
            volumen = estudioImport.importarPorDoi("10.1080/02640414.2016.1210197",
                    "Revisión sistemática y meta-regresión de 15 estudios. A mayor número de series semanales por grupo muscular, mayor aumento de masa muscular.");
            carga = estudioImport.importarPorDoi("10.1519/JSC.0000000000002200",
                    "Meta-análisis de 21 estudios con series al fallo. Las cargas altas dan más fuerza máxima; la hipertrofia es comparable con cargas bajas y altas.");
            proteina = estudioImport.importarPorDoi("10.1136/bjsports-2017-097608",
                    "Meta-análisis de 49 ensayos (1863 participantes). La suplementación con proteína mejora de forma modesta fuerza y masa magra; por encima de ~1,6 g/kg/día no aporta más.");
        } catch (RuntimeException e) {
            log.warn("No se pudieron importar los estudios (¿sin conexión?). Se reintentará al reiniciar: {}",
                    e.getMessage());
            return;
        }

        Mito m1 = mito("¿Hay que tomar proteína justo después de entrenar?",
                Veredicto.A_MEDIAS, Evidencia.MEDIA, "Nutrición",
                "La \"ventana anabólica\" es mucho más amplia de lo que se creía. Importa más la proteína total del día que el momento exacto de la toma.");
        m1.addEstudio(timing, Resultado.CONTRADICE,
                "El momento de la toma no marca diferencias al igualar la proteína total.");
        m1.addEstudio(proteina, Resultado.APOYA,
                "Lo que sí suma es llegar a una ingesta diaria adecuada de proteína.");

        Mito m2 = mito("¿Más series por semana dan más músculo?",
                Veredicto.VERDADERO, Evidencia.ALTA, "Entrenamiento",
                "Dentro de un rango razonable, más volumen semanal produce más hipertrofia.");
        m2.addEstudio(volumen, Resultado.APOYA,
                "Relación dosis-respuesta entre series semanales y masa muscular.");

        Mito m3 = mito("¿Hay que levantar siempre pesado para ganar músculo?",
                Veredicto.A_MEDIAS, Evidencia.MEDIA, "Entrenamiento",
                "Para hipertrofia valen cargas ligeras cerca del fallo; para fuerza máxima conviene la carga alta.");
        m3.addEstudio(carga, Resultado.CONTRADICE,
                "Hipertrofia comparable con cargas bajas y altas; la fuerza máxima favorece las cargas altas.");

        Mito m4 = mito("¿Los suplementos de proteína aumentan la masa muscular?",
                Veredicto.VERDADERO, Evidencia.ALTA, "Suplementos",
                "Ayudan a alcanzar la proteína diaria y aportan una mejora modesta sobre el entrenamiento solo.");
        m4.addEstudio(proteina, Resultado.APOYA,
                "Efecto pequeño pero consistente sobre masa magra y fuerza.");

        mitoDAO.saveAll(List.of(m1, m2, m3, m4));

        Ejercicio sentadilla = ejercicio("Sentadilla",
                "Ejercicio multiarticular de tren inferior.", "Piernas");
        sentadilla.addEstudio(volumen,
                "Referencia sobre el volumen semanal por grupo muscular.");

        Ejercicio press = ejercicio("Press de banca",
                "Empuje horizontal con barra.", "Pecho");
        press.addEstudio(carga,
                "Funciona tanto con cargas ligeras como pesadas llevando las series cerca del fallo.");

        ejercicioDAO.saveAll(List.of(sentadilla, press));
        log.info("Datos iniciales cargados: 4 estudios importados, 4 mitos y 2 ejercicios.");
    }

    private Mito mito(String pregunta, Veredicto veredicto, Evidencia evidencia,
            String categoria, String resumen) {
        Mito m = new Mito();
        m.setPregunta(pregunta);
        m.setVeredicto(veredicto);
        m.setEvidencia(evidencia);
        m.setCategoria(categoria);
        m.setResumen(resumen);
        m.setFechaRevision(LocalDate.now());
        return m;
    }

    private Ejercicio ejercicio(String nombre, String descripcion, String grupo) {
        Ejercicio ej = new Ejercicio();
        ej.setNombre(nombre);
        ej.setDescripcion(descripcion);
        ej.setGrupoMuscular(grupo);
        return ej;
    }
}