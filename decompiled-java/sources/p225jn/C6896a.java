package p225jn;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6236j;

/* JADX INFO: renamed from: jn.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6896a<T> extends AbstractC6234h<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC6234h<T> f27166a;

    public C6896a(AbstractC6234h<T> abstractC6234h) {
        this.f27166a = abstractC6234h;
    }

    @Override // hn.AbstractC6234h
    public T fromJson(AbstractC6239m abstractC6239m) {
        if (abstractC6239m.mo26973w() != AbstractC6239m.c.NULL) {
            return this.f27166a.fromJson(abstractC6239m);
        }
        throw new C6236j("Unexpected null at " + abstractC6239m.m26974x());
    }

    @Override // hn.AbstractC6234h
    public void toJson(AbstractC6246t abstractC6246t, T t8) {
        if (t8 != null) {
            this.f27166a.toJson(abstractC6246t, t8);
            return;
        }
        throw new C6236j("Unexpected null at " + abstractC6246t.m27041x());
    }

    public String toString() {
        return this.f27166a + ".nonNull()";
    }
}
