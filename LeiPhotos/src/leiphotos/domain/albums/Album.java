package leiphotos.domain.albums;

import leiphotos.domain.core.MainLibrary;

/**
 * Representa um álbum normal que observa uma MainLibrary
 * para se manter atualizado.
 */
public class Album extends AAlbum {

    /**
     * Construtor de um álbum
     * 
     * @param name Nome do álbum
     * @param lib  A biblioteca principal que este álbum observa
     * @requires lib != null
     */
    public Album(String name, MainLibrary lib) {
        super(name);

        lib.registerListener(this);
    }
}
