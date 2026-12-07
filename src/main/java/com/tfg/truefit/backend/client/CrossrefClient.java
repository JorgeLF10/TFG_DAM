package com.tfg.truefit.backend.client;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.tfg.truefit.backend.exception.PeticionInvalidaException;

@Component
public class CrossrefClient {

    private static final int MAX_AUTORES = 6;
    private static final String[] CLAVES_FECHA = { "issued", "published-print", "published-online", "created" };

    private final RestClient restClient;

    public CrossrefClient(@Value("${app.crossref.mailto:}") String mailto) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(5));
        factory.setReadTimeout(Duration.ofSeconds(10));

        String agente = mailto.isBlank() ? "TrueFit/1.0" : "TrueFit/1.0 (mailto:" + mailto + ")";
        this.restClient = RestClient.builder()
                .baseUrl("https://api.crossref.org")
                .requestFactory(factory)
                .defaultHeader(HttpHeaders.USER_AGENT, agente)
                .build();
    }

    @SuppressWarnings("unchecked")
    public MetadatosEstudio buscarPorDoi(String doi) {
        Map<String, Object> respuesta;
        try {
            respuesta = restClient.get()
                    .uri("/works/{doi}", doi)
                    .retrieve()
                    .body(new ParameterizedTypeReference<Map<String, Object>>() {
                    });
        } catch (HttpClientErrorException.NotFound e) {
            throw new PeticionInvalidaException("No se encontró el DOI: " + doi);
        } catch (RestClientException e) {
            throw new IllegalStateException("No se pudo consultar Crossref: " + e.getMessage(), e);
        }

        Object cuerpo = respuesta == null ? null : respuesta.get("message");
        if (!(cuerpo instanceof Map<?, ?>)) {
            throw new IllegalStateException("Respuesta inesperada de Crossref para el DOI " + doi);
        }
        Map<String, Object> msg = (Map<String, Object>) cuerpo;

        String titulo = limpiar(primero(msg.get("title")));
        String autores = formatearAutores(msg.get("author"));
        Integer año = extraerAño(msg);

        if (titulo == null || autores.isBlank() || año == null) {
            throw new PeticionInvalidaException("Crossref no devolvió título, autores o año para el DOI " + doi);
        }
        return new MetadatosEstudio(titulo, autores, año, primero(msg.get("container-title")));
    }

    private String primero(Object lista) {
        if (lista instanceof List<?> l && !l.isEmpty() && l.get(0) != null) {
            return l.get(0).toString().trim();
        }
        return null;
    }

    private String limpiar(String texto) {
        if (texto == null) {
            return null;
        }
        return texto.replaceAll("<[^>]+>", "").replaceAll("\\s+", " ").trim();
    }

    private String texto(Object o) {
        if (o == null) {
            return null;
        }
        String s = o.toString().trim();
        return s.isEmpty() ? null : s;
    }

    private String formatearAutores(Object lista) {
        if (!(lista instanceof List<?> autores) || autores.isEmpty()) {
            return "";
        }
        List<String> nombres = new ArrayList<>();
        for (Object o : autores) {
            if (!(o instanceof Map<?, ?> a)) {
                continue;
            }
            String familia = texto(a.get("family"));
            String nombre = texto(a.get("given"));
            if (familia == null) {
                String grupo = texto(a.get("name"));
                if (grupo != null) {
                    nombres.add(grupo);
                }
                continue;
            }
            nombres.add(nombre == null ? familia : familia + " " + iniciales(nombre));
        }
        if (nombres.size() > MAX_AUTORES) {
            return String.join(", ", nombres.subList(0, MAX_AUTORES)) + " et al.";
        }
        return String.join(", ", nombres);
    }

    private String iniciales(String nombre) {
        StringBuilder sb = new StringBuilder();
        for (String parte : nombre.split("[\\s\\-.]+")) {
            if (!parte.isEmpty()) {
                sb.append(Character.toUpperCase(parte.charAt(0)));
            }
        }
        return sb.toString();
    }

    private Integer extraerAño(Map<String, Object> msg) {
        for (String clave : CLAVES_FECHA) {
            if (msg.get(clave) instanceof Map<?, ?> fecha
                    && fecha.get("date-parts") instanceof List<?> partes
                    && !partes.isEmpty()
                    && partes.get(0) instanceof List<?> primera
                    && !primera.isEmpty()
                    && primera.get(0) instanceof Number n) {
                return n.intValue();
            }
        }
        return null;
    }
}