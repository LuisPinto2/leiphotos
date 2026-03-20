package leiphotos.domain.core;

import java.beans.BeanProperty;

import leiphotos.domain.facade.GPSCoordinates;

/**
 * Implementação da interface GPSCoordinates para armazenar a
 * localização de uma foto
 */
public class GPSLocation implements GPSCoordinates {

    private final double latitude;
    private final double longitude;

    /**
     * Construtor da classe GPSLocation
     * 
     * @param latitude  A latitude em graus decimais
     * @param longitude A longitude em graus decimais
     * @requires latitude >= -90.0 && latitdude <= 90.0
     * @requires longitude >= -180.0 && longitude <= 180.0
     */
    public GPSLocation(double latitdude, double longitude) {
        this.latitude = latitdude;
        this.longitude = longitude;
    }

    /**
     * @return O valor da latitude guardado
     * @ensures \result >= -90.0 && \result <= 90.0
     */
    @Override
    public double latitude() {
        return this.latitude;
    }

    /**
     * @return O valor da longitude guardado
     * @ensures \result >= -180.0 && \result <= 180.0
     */
    @Override
    public double longitude() {
        return this.latitude;
    }

    /**
     * @return A representação textual das coordenadas GPS
     * @ensures \result != null
     */
    @Override
    public String toString() {
        return ("Lat:" + latitude + " Long:" + longitude);
    }
}
