package leiphotos.domain.core;

import leiphotos.domain.facade.GPSCoordinates;
import leiphotos.utils.RegExpMatchable;

/**
 * Representa uma localização GPS imutável.
 * 
 * @param latitude    A latitude em graus
 * @param longitude   A longitude em graus
 * @param description A descrição textual da localização
 * @requires latitude >= -90.0 && latitude <= 90.0
 * @requires longitude >= -180.0 && longitude <= 180.0
 * @requires description != null
 */
public record GPSLocation(double latitude, double longitude, String description)
        implements GPSCoordinates, RegExpMatchable {

    @Override
    public boolean matches(String regexp) {
        if (regexp == null) {
            throw new IllegalArgumentException("A expressão regular não pode ser nula.");
        }
        return description.matches(regexp);
    }
}