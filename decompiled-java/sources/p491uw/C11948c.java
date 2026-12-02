package p491uw;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.C6236j;
import mv.AbstractC8403i0;
import p115ew.C4728h;
import p115ew.InterfaceC4726g;
import p445sw.InterfaceC11141h;

/* JADX INFO: renamed from: uw.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C11948c<T> implements InterfaceC11141h<AbstractC8403i0, T> {

    /* JADX INFO: renamed from: b */
    public static final C4728h f43861b = C4728h.m22440c("EFBBBF");

    /* JADX INFO: renamed from: a */
    public final AbstractC6234h<T> f43862a;

    public C11948c(AbstractC6234h<T> abstractC6234h) {
        this.f43862a = abstractC6234h;
    }

    @Override // p445sw.InterfaceC11141h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T mo43814a(AbstractC8403i0 abstractC8403i0) {
        InterfaceC4726g source = abstractC8403i0.getSource();
        try {
            C4728h c4728h = f43861b;
            if (source.mo22380V1(0L, c4728h)) {
                source.skip(c4728h.m22450I());
            }
            AbstractC6239m abstractC6239mM26947u = AbstractC6239m.m26947u(source);
            T tFromJson = this.f43862a.fromJson(abstractC6239mM26947u);
            if (abstractC6239mM26947u.mo26973w() != AbstractC6239m.c.END_DOCUMENT) {
                throw new C6236j("JSON document was not fully consumed.");
            }
            abstractC8403i0.close();
            return tFromJson;
        } catch (Throwable th2) {
            abstractC8403i0.close();
            throw th2;
        }
    }
}
