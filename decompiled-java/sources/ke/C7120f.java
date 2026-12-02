package ke;

import java.io.Serializable;
import je.C6862j;
import je.C6866n;
import je.InterfaceC6858f;

/* JADX INFO: renamed from: ke.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C7120f<F, T> extends AbstractC7135m0<F> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6858f<F, ? extends T> f27876a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7135m0<T> f27877b;

    public C7120f(InterfaceC6858f<F, ? extends T> interfaceC6858f, AbstractC7135m0<T> abstractC7135m0) {
        this.f27876a = (InterfaceC6858f) C6866n.m28866l(interfaceC6858f);
        this.f27877b = (AbstractC7135m0) C6866n.m28866l(abstractC7135m0);
    }

    @Override // ke.AbstractC7135m0, java.util.Comparator
    public int compare(F f10, F f11) {
        return this.f27877b.compare(this.f27876a.apply(f10), this.f27876a.apply(f11));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7120f) {
            C7120f c7120f = (C7120f) obj;
            if (this.f27876a.equals(c7120f.f27876a) && this.f27877b.equals(c7120f.f27877b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return C6862j.m28849b(this.f27876a, this.f27877b);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f27877b);
        String strValueOf2 = String.valueOf(this.f27876a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append(".onResultOf(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
