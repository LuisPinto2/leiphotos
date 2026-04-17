package leiphotos.domain.metadatareader;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import leiphotos.services.JavaXTJpegMetadataReader;

public class JavaXTMetadataReaderAdapter implements JpegMetadataReader {

    private final JavaXTJpegMetadataReader service;

    private static final DateTimeFormatter EXIF_FORMATTER = DateTimeFormatter.ofPattern("yyyy:MM:dd HH:mm:ss");

    /**
     * Construtor que inicializa o serviço e gere exceções de ficheiros
     * 
     * @param file O ficheiro JPEG a ler
     * @throws FileNotFoundException Se o ficheiro não existir
     * @throws JpegMetadataException Se ocorrer um erro na extração dos metadados
     */
    public JavaXTMetadataReaderAdapter(File file) throws FileNotFoundException, JpegMetadataException {
        if (file == null || !file.exists()) {
            throw new FileNotFoundException("Ficheiro não encontrado.");
        }

        try {
            this.service = new JavaXTJpegMetadataReader(file);
        } catch (Exception e) {
            throw new JpegMetadataException("Erro ao processar metadados.", e);
        }
    }

    @Override
    public String getCamera() {
        return service.getCamera();
    }

    @Override
    public String getManufacturer() {
        return service.getManufacturer();
    }

    @Override
    public LocalDateTime getDate() {
        String dateStr = service.getDate();
        if (dateStr == null) {
            return LocalDateTime.now();
        }

        try {
            return LocalDateTime.parse(dateStr, EXIF_FORMATTER);
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }

    @Override
    public String getAperture() {
        return service.getAperture();
    }

    @Override
    public double[] getGpsLocation() {
        return service.getGPS();
    }
}