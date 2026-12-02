package p297n0;

import p144g0.InterfaceC5496c2;
import p549x2.C12778g;

/* JADX INFO: renamed from: n0.b4 */
/* JADX INFO: loaded from: classes.dex */
public final class C8450b4 implements InterfaceC5496c2 {

    /* JADX INFO: renamed from: d */
    public final long f32333d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5496c2 f32334e;

    public C8450b4(long j10, InterfaceC5496c2 interfaceC5496c2) {
        C12778g.m48582b(j10 >= 0, "Timeout must be non-negative.");
        this.f32333d = j10;
        this.f32334e = interfaceC5496c2;
    }

    @Override // p144g0.InterfaceC5496c2
    /* JADX INFO: renamed from: a */
    public long mo25043a() {
        return this.f32333d;
    }

    @Override // p144g0.InterfaceC5496c2
    /* JADX INFO: renamed from: e */
    public InterfaceC5496c2.c mo25037e(InterfaceC5496c2.b bVar) {
        InterfaceC5496c2.c cVarMo25037e = this.f32334e.mo25037e(bVar);
        return (mo25043a() <= 0 || bVar.mo25047p() < mo25043a() - cVarMo25037e.m25049b()) ? cVarMo25037e : InterfaceC5496c2.c.f21512d;
    }
}
