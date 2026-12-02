package ke;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: renamed from: ke.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7115c0<T> extends AbstractC7135m0<Iterable<T>> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator<? super T> f27875a;

    public C7115c0(Comparator<? super T> comparator) {
        this.f27875a = comparator;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7115c0) {
            return this.f27875a.equals(((C7115c0) obj).f27875a);
        }
        return false;
    }

    @Override // ke.AbstractC7135m0, java.util.Comparator
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compare(Iterable<T> iterable, Iterable<T> iterable2) {
        Iterator<T> it = iterable.iterator();
        Iterator<T> it2 = iterable2.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext()) {
                return 1;
            }
            int iCompare = this.f27875a.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return it2.hasNext() ? -1 : 0;
    }

    public int hashCode() {
        return this.f27875a.hashCode() ^ 2075626741;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f27875a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
        sb2.append(strValueOf);
        sb2.append(".lexicographical()");
        return sb2.toString();
    }
}
