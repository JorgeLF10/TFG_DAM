package com.tfg.truefit.backend.BO;

import com.tfg.truefit.backend.entity.EstudioCientifico;

public interface EstudioImportBO {

    /** Importa un estudio por DOI y el resumen es el texto propio de TrueFit. */
    EstudioCientifico importarPorDoi(String doi, String resumen);
}