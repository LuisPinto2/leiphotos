package leiphotos.domain.core;

import java.util.*;
import leiphotos.domain.facade.IPhoto;

/**
 * Biblioteca de fotos recentemente eliminadas.
 * Faz a limpeza automática com base num intervalo de tempo (20s).
 */
public class RecentlyDeletedLibrary extends ATrashLibrary {

    private static final long DEFAULT_CHECK_INTERVAL = 1000; // Tempo entre verificações (ms)
    private static final long DEFAULT_MAX_AGE = 15000; // Tempo de vida da foto no lixo

    private long lastCleanupTime;
    private final long checkInterval;
    private final long maxPhotoAge;
    private final Map<IPhoto, Long> arrivalTimes;

    /**
     * Construtor por omissão.
     * Cria uma biblioteca de itens eliminados com as configurações default:
     * Intervalo de verificação de limpeza: 1 segundo
     * Tempo máximo de permanência no lixo: 15 segundos
     * 
     * @ensures getPhotos().isEmpty() && this.checkInterval = 1000 &&
     *          this.maxPhotoAge = 15000
     */
    public RecentlyDeletedLibrary() {
        this(DEFAULT_CHECK_INTERVAL, DEFAULT_MAX_AGE);
    }

    /**
     * Construtor que permite definir os tempos de expiração e limpeza
     * 
     * @param checkInterval O intervalo de tempo (em milissegundos) entre cada
     *                      verificação do processo de limpeza
     * @param maxPhotoAge   O tempo máximo (em milissegundos) que uma foto pode
     *                      ficar no lixo antes de ser removida permanentemente
     * @requires checkInterval > 0 && maxPhotoAge > 0
     * @ensures getPhotos().isEmpty()
     */
    public RecentlyDeletedLibrary(long checkInterval, long maxPhotoAge) {
        super();
        this.checkInterval = checkInterval;
        this.maxPhotoAge = maxPhotoAge;
        this.lastCleanupTime = System.currentTimeMillis();
        this.arrivalTimes = new HashMap<>();
    }

    @Override
    public boolean addPhoto(IPhoto photo) {
        // "Copiar" o comportamento do pai e adicionar o tempo
        if (super.addPhoto(photo)) {
            arrivalTimes.put(photo, System.currentTimeMillis());
            return true;
        }
        return false;
    }

    @Override
    public boolean deletePhoto(IPhoto photo) {
        // "Copiar" o comportamento do pai e limpar o tempo
        if (super.deletePhoto(photo)) {
            arrivalTimes.remove(photo);
            return true;
        }
        return false;
    }

    @Override
    protected boolean cleaningTime() {
        long now = System.currentTimeMillis();
        return (now - lastCleanupTime) >= checkInterval;
    }

    @Override
    protected void clean() {
        long now = System.currentTimeMillis();

        List<IPhoto> toDelete = new ArrayList<>();
        for (IPhoto photo : trashPhotos) {
            Long addedAt = arrivalTimes.get(photo);
            if (addedAt != null && (now - addedAt) >= maxPhotoAge) {
                toDelete.add(photo);
            }
        }
        for (IPhoto photo : toDelete) {
            trashPhotos.remove(photo);
            arrivalTimes.remove(photo);
        }
        this.lastCleanupTime = now;
    }

    @Override
    public boolean deleteAll() {
        boolean removed = super.deleteAll();
        if (removed) {
            arrivalTimes.clear();
        }
        return removed;
    }
}