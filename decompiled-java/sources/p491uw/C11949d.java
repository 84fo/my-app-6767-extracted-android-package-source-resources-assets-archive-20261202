package p491uw;

import hn.AbstractC6234h;
import mv.AbstractC8399g0;
import mv.C8389b0;
import p115ew.InterfaceC4724f;

/* JADX INFO: renamed from: uw.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C11949d<T> extends AbstractC8399g0 {

    /* JADX INFO: renamed from: c */
    public final AbstractC6234h<T> f43863c;

    /* JADX INFO: renamed from: d */
    public final T f43864d;

    public C11949d(AbstractC6234h<T> abstractC6234h, T t8) {
        this.f43863c = abstractC6234h;
        this.f43864d = t8;
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: b */
    public C8389b0 getF31932c() {
        return C11947b.f43858c;
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: h */
    public void mo34228h(InterfaceC4724f interfaceC4724f) {
        this.f43863c.toJson(interfaceC4724f, this.f43864d);
    }
}
