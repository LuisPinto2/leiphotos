package leiphotos.domain.core;

import java.util.*;
import leiphotos.domain.facade.IPhoto;

/**
 * Biblioteca de fotos recentemente eliminadas.
 * Faz a limpeza automática com base num intervalo de tempo (20s).
 */
public class RecentlyDeletedLibrary extends ATrashLibrary {

    private long lastCleanupTime;
    private final long checkInterval; // Tempo entre verificações
    private final long maxPhotoAge; // Tempo de vida da foto no lixo
    private final Map<IPhoto, Long> arrivalTimes;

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
        Iterator<IPhoto> it = trashPhotos.iterator();

        while (it.hasNext()) {
            IPhoto photo = it.next();
            Long addedAt = arrivalTimes.get(photo); // Usa Long (em vez de long) para poder comparar com null

            if (addedAt != null && (now - addedAt) >= maxPhotoAge) {
                it.remove();
                arrivalTimes.remove(photo);
            }
        }
        this.lastCleanupTime = now;
    }
}