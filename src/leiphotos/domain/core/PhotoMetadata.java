package leiphotos.domain.core;

import leiphotos.domain.facade.GPSCoordinates;
import leiphotos.utils.RegExpMatchable;
import java.util.Date;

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
public record PhotoMetadata(GPSCoordinates location, Date date, String camera, String manufacturer)
        implements RegExpMatchable {

    @Override
    public boolean matches(String regexp) {
        return ((RegExpMatchable) location).matches(regexp) ||
                camera.matches(regexp) ||
                manufacturer.matches(regexp); // Lógica "OR" pois em pesquisas interessa UM dos campos
    }

}
