package p331ob;

import p329o9.C9177s;
import p501v9.InterfaceC11999e;

/* JADX INFO: renamed from: ob.ud */
/* JADX INFO: loaded from: classes.dex */
public final class C9553ud {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11999e f36004a;

    /* JADX INFO: renamed from: b */
    public long f36005b;

    public C9553ud(InterfaceC11999e interfaceC11999e) {
        C9177s.m37507l(interfaceC11999e);
        this.f36004a = interfaceC11999e;
    }

    /* JADX INFO: renamed from: a */
    public final void m38214a() {
        this.f36005b = this.f36004a.mo46535b();
    }

    /* JADX INFO: renamed from: b */
    public final void m38215b() {
        this.f36005b = 0L;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m38216c(long j10) {
        return this.f36005b == 0 || this.f36004a.mo46535b() - this.f36005b >= 3600000;
    }
}
