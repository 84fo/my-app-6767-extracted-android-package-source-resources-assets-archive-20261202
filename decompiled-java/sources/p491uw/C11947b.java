package p491uw;

import hn.AbstractC6234h;
import hn.AbstractC6246t;
import mv.AbstractC8399g0;
import mv.C8389b0;
import p115ew.C4722e;
import p445sw.InterfaceC11141h;

/* JADX INFO: renamed from: uw.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C11947b<T> implements InterfaceC11141h<T, AbstractC8399g0> {

    /* JADX INFO: renamed from: c */
    public static final C8389b0 f43858c = C8389b0.m34183e("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: a */
    public final AbstractC6234h<T> f43859a;

    /* JADX INFO: renamed from: b */
    public final boolean f43860b;

    public C11947b(AbstractC6234h<T> abstractC6234h, boolean z10) {
        this.f43859a = abstractC6234h;
        this.f43860b = z10;
    }

    @Override // p445sw.InterfaceC11141h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC8399g0 mo43814a(T t8) {
        if (this.f43860b) {
            return new C11949d(this.f43859a, t8);
        }
        C4722e c4722e = new C4722e();
        this.f43859a.toJson(AbstractC6246t.m27027r(c4722e), t8);
        return AbstractC8399g0.m34405c(f43858c, c4722e.mo22371J2());
    }
}
