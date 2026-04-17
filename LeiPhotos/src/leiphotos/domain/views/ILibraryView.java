package leiphotos.domain.views;

import java.util.Comparator;
import java.util.List;
import leiphotos.domain.facade.IPhoto;

/**
 * Interface que representa vistas de bibliotecas.
 * Uma vista permite filtrar e ordenar fotos de uma biblioteca original.
 */
public interface ILibraryView {

    /**
     * Permite definir o critério de ordenação usado na vista.
     * 
     * @param c O comparador que define a ordem das fotos.
     * @requires c != null
     */
    void setComparator(Comparator<IPhoto> c);

    /**
     * Retorna o número de fotos que pertencem à vista atualmente.
     * 
     * @return O total de fotos filtradas.
     * @ensures \result >= 0
     */
    int numberOfPhotos();

    /**
     * Retorna a lista de fotos pertencentes à vista pela ordem
     * determinada pelo critério de ordenação corrente.
     * 
     * @return Lista de fotos filtradas e ordenadas.
     * @ensures \result != null
     */
    List<IPhoto> getPhotos();

    /**
     * Retorna as fotos da vista que correspondem à expressão regular dada,
     * pela ordem determinada pelo critério de ordenação corrente.
     * 
     * @param regexp A expressão regular para filtrar as fotos
     * @requires regexp != null
     * @return Lista de fotos que fazem match com a regexp
     * @ensures \result != null
     */
    List<IPhoto> getMatches(String regexp);
}