package leiphotos.domain.core;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;

import leiphotos.domain.metadatareader.JpegMetadataException;
import leiphotos.domain.metadatareader.JpegMetadataReader;
import leiphotos.domain.metadatareader.JpegMetadataReaderFactory;

/**
 * Fábrica responsável por fornecer instâncias de Photo,
 * isola a implementação completa.
 */
public enum PhotoFactory {
    INSTANCE;

    /**
     * Cria uma instância de Photo a partir de um ficheiro, extraindo os seus
     * metadados
     * 
     * @param title           O título a atribuir à foto
     * @param pathToPhotoFile O caminho para o ficheiro JPEG
     * @return Uma nova instância de Photo preenchida com os metadados
     * @throws FileNotFoundException Se o ficheiro não for encontrado no caminho
     *                               especificado
     */
    public Photo createPhoto(String title, String pathToPhotoFile)
            throws FileNotFoundException {
        File f = new File(pathToPhotoFile);

        if (!f.exists()) {
            throw new FileNotFoundException("Ficheiro não encontrado.");
        }

        try {
            // Obter o leitor através da factory de JpegMetadataReader
            JpegMetadataReader reader = JpegMetadataReaderFactory.INSTANCE.createMetadataReader(f);

            // Extrair dados do leitor
            LocalDateTime date = reader.getDate();
            String camera = reader.getCamera();
            String manufacturer = reader.getManufacturer();
            double[] coords = reader.getGpsLocation(); // result[0] longitude, result[1] latitude

            // Criar a localização GPS se houverem dados para tal
            GPSLocation location = null;
            if (coords != null && coords.length == 2) {
                // TODO: É necessário um construtor sem descrição? Se sim, o que fazer
                // ao preencher as coordenadas
                location = new GPSLocation(coords[1], coords[0], ""); // (Latitude, Longitude, Descrição)
            }

            PhotoMetadata metadata = new PhotoMetadata(java.util.Optional.of(location), date, camera, manufacturer);
            return new Photo(title, LocalDateTime.now(), metadata, f); // (title, dateAddedToLib, metadata, File
                                                                       // pathToFile)
        } catch (JpegMetadataException e) {
            // TODO: O que fazer se há um erro na leitura/extração dos metadados
            throw new RuntimeException("Não foi possível criar a foto: metadados inválidos.");
        }
    }
}
