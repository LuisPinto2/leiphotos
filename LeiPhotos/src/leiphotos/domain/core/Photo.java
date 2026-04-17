package leiphotos.domain.core;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import leiphotos.domain.facade.GPSCoordinates;
import leiphotos.domain.facade.IPhoto;
import leiphotos.utils.RegExpMatchable;

/**
 * Representa uma fotografia mutável no sistema.
 * 
 * @requires title != null && dateAddedToLib != null && metadata != null &&
 *           pathToFile != null
 */
public class Photo implements IPhoto, RegExpMatchable {

    private String title;
    private final LocalDateTime dateAddedToLib;
    private final PhotoMetadata metadata;
    private final File pathToFile;
    private boolean isFavourite;
    private final long size;

    /**
     * Construtor da classe.
     * 
     * @requires title != null && dateAddedToLib != null && metadata != null &&
     *           pathToFile != null
     */
    public Photo(String title, LocalDateTime dateAddedToLib, PhotoMetadata metadata, File pathToFile) {
        this.title = title;
        this.dateAddedToLib = dateAddedToLib;
        this.metadata = metadata;
        this.pathToFile = pathToFile;
        this.isFavourite = false;
        this.size = pathToFile.length();
    }

    @Override
    public String title() {
        return this.title;
    }

    @Override
    public LocalDateTime capturedDate() {
        return metadata.date();
    }

    @Override
    public LocalDateTime addedDate() {
        return this.dateAddedToLib;
    }

    @Override
    public boolean isFavourite() {
        return this.isFavourite;
    }

    @Override
    public void toggleFavourite() {
        this.isFavourite = !this.isFavourite;
    }

    // Optional pois nem todas as fotografias têm localização GPS: Caso não tenha
    // devolve Optional.empty()
    @Override
    public Optional<? extends GPSCoordinates> getPlace() {
        return metadata.location();
    }

    @Override
    public long size() {
        return this.size;
    }

    @Override
    public File file() {
        return this.pathToFile;
    }

    @Override
    public boolean matches(String regexp) {
        return title.matches(regexp) || metadata.matches(regexp) || pathToFile.getName().matches(regexp);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Photo other = (Photo) obj;
        return java.util.Objects.equals(this.file(), other.file());
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.file());
    }

    /**
     * Devolve os metadados da fotografia
     * 
     * @return Os metadados associados a esta foto
     */
    public PhotoMetadata getMetadata() {
        return this.metadata;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("File:").append(pathToFile.getPath()).append("\n");
        sb.append(" Title:").append(title)
                .append(" Added:").append(dateAddedToLib.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")))
                .append(" Size:").append(String.format("%,d", size)).append("\n");
        sb.append(" [").append(metadata.toString()).append("]");
        if (isFavourite)
            sb.append(" FAV");
        return sb.toString();
    }
}
