package leiphotos.domain.core;

import leiphotos.domain.facade.GPSCoordinates;
import leiphotos.utils.RegExpMatchable;

public record GPSLocation(double latitude, double longitude, String description)
        implements GPSCoordinates, RegExpMatchable {

    /**
     * @requires latitude >= -90.0 && latitude <= 90.0
     * @requires longitude >= -180.0 && longitude <= 180.0
     * @requires description != null
     */
    public GPSLocation {
        if (description == null) {
            throw new IllegalArgumentException("A descrição não pode ser nula.");
        }
        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Latitude inválida. O valor deve estar contido entre -90 e 90.");
        }
        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Longitude inválida. O valor deve estar contido entre -180 e 180.");
        }
    }

    @Override
    public boolean matches(String regexp) {
        if (regexp == null) {
            throw new IllegalArgumentException("A expressão regular não pode ser nula.");
        }
        return description.matches(regexp);
    }
}