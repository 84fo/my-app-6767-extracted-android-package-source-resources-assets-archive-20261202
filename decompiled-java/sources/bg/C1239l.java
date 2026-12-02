package bg;

import p076dg.AbstractC3840d;
import p457tb.C11292k;

/* JADX INFO: renamed from: bg.l */
/* JADX INFO: loaded from: classes2.dex */
public class C1239l implements InterfaceC1242o {

    /* JADX INFO: renamed from: a */
    public final C11292k<String> f5097a;

    public C1239l(C11292k<String> c11292k) {
        this.f5097a = c11292k;
    }

    @Override // bg.InterfaceC1242o
    /* JADX INFO: renamed from: a */
    public boolean mo6703a(Exception exc) {
        return false;
    }

    @Override // bg.InterfaceC1242o
    /* JADX INFO: renamed from: b */
    public boolean mo6704b(AbstractC3840d abstractC3840d) {
        if (!abstractC3840d.m19587l() && !abstractC3840d.m19586k() && !abstractC3840d.m19584i()) {
            return false;
        }
        this.f5097a.m44266e(abstractC3840d.mo19555d());
        return true;
    }
}
