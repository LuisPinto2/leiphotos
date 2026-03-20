package leiphotos.domain.metadatareader;

import java.io.File;
import java.io.FileNotFoundException;

/**
 * Fábrica responsável por fornecer instâncias de JpegMetadataReader,
 * isola a implementação completa.
 */
public enum JpegMetadataReaderFactory {
    INSTANCE;

    /**
     * Cria e fornece um leitor de metadados para o ficheiro especificado.
     * 
     * @param file O ficheiro JPEG do qual se pretende extrair os metadados
     * @return Uma instância de JpegMetadataReader
     * @throws JpegMetadataException Se ocorrer um erro na extração/processamento
     *                               dos metadados
     * @throws FileNotFoundException Se o ficheiro indicado não existir
     */
    public JpegMetadataReader createMetadataReader(File file)
            throws JpegMetadataException, FileNotFoundException {
        return new JavaXTMetadataReaderAdapter(file);
    }
}
