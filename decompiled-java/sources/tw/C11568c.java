package tw;

import mv.AbstractC8403i0;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.C7555m;
import p445sw.InterfaceC11141h;
import tg.C11375a;
import tg.EnumC11376b;

/* JADX INFO: renamed from: tw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C11568c<T> implements InterfaceC11141h<AbstractC8403i0, T> {

    /* JADX INFO: renamed from: a */
    public final C7548f f42363a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7542a0<T> f42364b;

    public C11568c(C7548f c7548f, AbstractC7542a0<T> abstractC7542a0) {
        this.f42363a = c7548f;
        this.f42364b = abstractC7542a0;
    }

    @Override // p445sw.InterfaceC11141h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T mo43814a(AbstractC8403i0 abstractC8403i0) {
        C11375a c11375aM31300p = this.f42363a.m31300p(abstractC8403i0.m34482c());
        try {
            T t8 = this.f42364b.read(c11375aM31300p);
            if (c11375aM31300p.mo38746Q() != EnumC11376b.END_DOCUMENT) {
                throw new C7555m("JSON document was not fully consumed.");
            }
            abstractC8403i0.close();
            return t8;
        } catch (Throwable th2) {
            abstractC8403i0.close();
            throw th2;
        }
    }
}
