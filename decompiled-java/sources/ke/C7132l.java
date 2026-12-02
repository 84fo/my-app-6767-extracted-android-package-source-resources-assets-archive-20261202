package ke;

import java.io.Serializable;
import java.util.Comparator;
import je.C6866n;

/* JADX INFO: renamed from: ke.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C7132l<T> extends AbstractC7135m0<T> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator<T> f27914a;

    public C7132l(Comparator<T> comparator) {
        this.f27914a = (Comparator) C6866n.m28866l(comparator);
    }

    @Override // ke.AbstractC7135m0, java.util.Comparator
    public int compare(T t8, T t10) {
        return this.f27914a.compare(t8, t10);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7132l) {
            return this.f27914a.equals(((C7132l) obj).f27914a);
        }
        return false;
    }

    public int hashCode() {
        return this.f27914a.hashCode();
    }

    public String toString() {
        return this.f27914a.toString();
    }
}
