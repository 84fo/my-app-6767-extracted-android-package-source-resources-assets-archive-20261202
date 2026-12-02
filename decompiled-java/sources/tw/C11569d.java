package tw;

import java.io.IOException;
import mv.AbstractC8399g0;
import mv.C8389b0;
import p115ew.InterfaceC4724f;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;

/* JADX INFO: renamed from: tw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C11569d<T> extends AbstractC8399g0 {

    /* JADX INFO: renamed from: c */
    public final C7548f f42365c;

    /* JADX INFO: renamed from: d */
    public final AbstractC7542a0<T> f42366d;

    /* JADX INFO: renamed from: e */
    public final T f42367e;

    public C11569d(C7548f c7548f, AbstractC7542a0<T> abstractC7542a0, T t8) {
        this.f42365c = c7548f;
        this.f42366d = abstractC7542a0;
        this.f42367e = t8;
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: b */
    public C8389b0 getMediaType() {
        return C11567b.f42359d;
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: h */
    public void mo34228h(InterfaceC4724f interfaceC4724f) throws IOException {
        C11567b.m44963c(interfaceC4724f, this.f42365c, this.f42366d, this.f42367e);
    }
}
