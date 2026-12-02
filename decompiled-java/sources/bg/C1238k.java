package bg;

import p076dg.AbstractC3840d;
import p457tb.C11292k;

/* JADX INFO: renamed from: bg.k */
/* JADX INFO: loaded from: classes2.dex */
public class C1238k implements InterfaceC1242o {

    /* JADX INFO: renamed from: a */
    public final C1243p f5095a;

    /* JADX INFO: renamed from: b */
    public final C11292k<AbstractC1240m> f5096b;

    public C1238k(C1243p c1243p, C11292k<AbstractC1240m> c11292k) {
        this.f5095a = c1243p;
        this.f5096b = c11292k;
    }

    @Override // bg.InterfaceC1242o
    /* JADX INFO: renamed from: a */
    public boolean mo6703a(Exception exc) {
        this.f5096b.m44265d(exc);
        return true;
    }

    @Override // bg.InterfaceC1242o
    /* JADX INFO: renamed from: b */
    public boolean mo6704b(AbstractC3840d abstractC3840d) {
        if (!abstractC3840d.m19586k() || this.f5095a.m6716f(abstractC3840d)) {
            return false;
        }
        this.f5096b.m44264c(AbstractC1240m.m6705a().mo6669b(abstractC3840d.mo19553b()).mo6671d(abstractC3840d.mo19554c()).mo6670c(abstractC3840d.mo19559h()).mo6668a());
        return true;
    }
}
