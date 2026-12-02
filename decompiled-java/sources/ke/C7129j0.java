package ke;

import java.io.Serializable;
import je.C6866n;

/* JADX INFO: renamed from: ke.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7129j0 extends AbstractC7135m0<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final C7129j0 f27913a = new C7129j0();

    @Override // ke.AbstractC7135m0, java.util.Comparator
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        C6866n.m28866l(comparable);
        C6866n.m28866l(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
