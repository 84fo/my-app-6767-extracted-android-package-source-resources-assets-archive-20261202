package p225jn;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;

/* JADX INFO: renamed from: jn.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6897b<T> extends AbstractC6234h<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC6234h<T> f27167a;

    public C6897b(AbstractC6234h<T> abstractC6234h) {
        this.f27167a = abstractC6234h;
    }

    @Override // hn.AbstractC6234h
    public T fromJson(AbstractC6239m abstractC6239m) {
        return abstractC6239m.mo26973w() == AbstractC6239m.c.NULL ? (T) abstractC6239m.mo26970p() : this.f27167a.fromJson(abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(AbstractC6246t abstractC6246t, T t8) {
        if (t8 == null) {
            abstractC6246t.mo27015p();
        } else {
            this.f27167a.toJson(abstractC6246t, t8);
        }
    }

    public String toString() {
        return this.f27167a + ".nullSafe()";
    }
}
