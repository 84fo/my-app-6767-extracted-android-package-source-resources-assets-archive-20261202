package p502vd;

import com.google.android.gms.tasks.Task;
import p457tb.C11296m;
import p457tb.InterfaceC11290j;

/* JADX INFO: renamed from: vd.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C12095z implements InterfaceC12032c {

    /* JADX INFO: renamed from: a */
    public final C12066n0 f44142a;

    /* JADX INFO: renamed from: b */
    public final C12084t0 f44143b;

    public C12095z(C12066n0 c12066n0, C12084t0 c12084t0) {
        this.f44142a = c12066n0;
        this.f44143b = c12084t0;
    }

    @Override // p502vd.InterfaceC12032c
    /* JADX INFO: renamed from: a */
    public final Task<InterfaceC12032c.c> mo46603a(final InterfaceC12032c.a aVar) {
        long jMo46606b = aVar.mo46606b();
        aVar.mo46605a();
        return this.f44142a.m46638d(jMo46606b, 0).mo12271o(new InterfaceC11290j() { // from class: vd.y
            @Override // p457tb.InterfaceC11290j
            public final Task then(Object obj) {
                return this.f44138a.m46649b(aVar, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Task m46649b(InterfaceC12032c.a aVar, Long l10) {
        final long jMo46606b = aVar.mo46606b();
        final long jLongValue = l10.longValue();
        aVar.mo46605a();
        final C12084t0 c12084t0 = this.f44143b;
        final int i10 = 0;
        return C11296m.m44272f(new InterfaceC12032c.c(jMo46606b, jLongValue, i10) { // from class: vd.s0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ long f44125b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ long f44126c;

            @Override // p502vd.InterfaceC12032c.c
            /* JADX INFO: renamed from: a */
            public final Task mo46610a(InterfaceC12032c.d dVar) {
                return this.f44124a.m46644a(this.f44125b, this.f44126c, 0, dVar);
            }
        });
    }
}
