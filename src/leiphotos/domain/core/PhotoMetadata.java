package leiphotos.domain.core;

import java.time.LocalDateTime;
import java.util.Optional;

import leiphotos.domain.facade.GPSCoordinates;
import leiphotos.utils.RegExpMatchable;

/**
 * Representa os metadados de uma fotografia, incluindo localização,
 * data, câmara e fabricante.
 * 
 * @param location     A localização GPS
 * @param date         A data em que a foto foi tirada
 * @param camera       O modelo da câmara
 * @param manufacturer O fabricante da câmara
 * @requires location != null && date != null && camera != null && manufacturer
 *           != null
 */
public record PhotoMetadata(Optional<? extends GPSLocation> location, LocalDateTime date, String camera,
        String manufacturer)
        implements RegExpMatchable {

    public PhotoMetadata(Optional<? extends GPSLocation> location, LocalDateTime date, String camera,
            String manufacturer) {

        if (date.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("A data da fotografia não pode ser após a data atual.");
        }

        this.location = location;
        this.date = date;
        this.camera = (camera == null) ? "" : camera;
        this.manufacturer = (manufacturer == null) ? "" : manufacturer;
    }

    @Override
    public boolean matches(String regexp) {
        boolean locationMatch = false;

        if (location.isPresent()) {
            GPSCoordinates loc = location.get();
            if (loc instanceof RegExpMatchable matchable) {
                locationMatch = matchable.matches(regexp);
            }
        }

        return locationMatch || camera.matches(regexp) || manufacturer.matches(regexp); // Lógica "OR" pois em pesquisas
                                                                                        // interessa UM dos campos
    }

}
