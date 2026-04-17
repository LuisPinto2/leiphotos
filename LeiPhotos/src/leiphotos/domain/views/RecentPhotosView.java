package leiphotos.domain.views;

import java.time.LocalDateTime;
import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.Photo;
import leiphotos.domain.facade.ViewsType;

/**
 * Vista que filtra as fotos da biblioteca principal capturadas
 * nos últimos 12 meses.
 */
public class RecentPhotosView extends MainLibraryView {

    /**
     * Construtor da vista.
     * 
     * @param library A biblioteca principal a observar.
     */
    public RecentPhotosView(MainLibrary library) {
        super(library, p -> {
            if (p instanceof Photo photo) {
                var md = photo.getMetadata();

                if (md != null && md.date() != null) {
                    // Critério: data da foto posterior a (Agora - 12 meses)
                    LocalDateTime limitDate = LocalDateTime.now().minusMonths(12);
                    return md.date().isAfter(limitDate);
                }
            }
            return false;
        });

        this.type = ViewsType.MOST_RECENT;
    }
}