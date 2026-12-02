package p331ob;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.Objects;
import pe.InterfaceC10010q;

/* JADX INFO: renamed from: ob.g9 */
/* JADX INFO: loaded from: classes.dex */
public final class C9315g9 implements InterfaceC10010q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9569vd f35364a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35365b;

    public C9315g9(C9566va c9566va, C9569vd c9569vd) {
        this.f35364a = c9569vd;
        Objects.requireNonNull(c9566va);
        this.f35365b = c9566va;
    }

    /* JADX INFO: renamed from: a */
    public final void m37829a() {
        C9397l7 c9397l7 = this.f35365b.f35744a;
        SparseArray sparseArrayM38133r = c9397l7.m38019x().m38133r();
        C9569vd c9569vd = this.f35364a;
        sparseArrayM38133r.put(c9569vd.f36056h, Long.valueOf(c9569vd.f36055g));
        C9464p6 c9464p6M38019x = c9397l7.m38019x();
        int[] iArr = new int[sparseArrayM38133r.size()];
        long[] jArr = new long[sparseArrayM38133r.size()];
        for (int i10 = 0; i10 < sparseArrayM38133r.size(); i10++) {
            iArr[i10] = sparseArrayM38133r.keyAt(i10);
            jArr[i10] = ((Long) sparseArrayM38133r.valueAt(i10)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        c9464p6M38019x.f35802o.m37979b(bundle);
    }

    @Override // pe.InterfaceC10010q
    public final void onFailure(Throwable th2) {
        C9566va c9566va = this.f35365b;
        c9566va.mo37719h();
        c9566va.m38263Z(false);
        C9397l7 c9397l7 = c9566va.f35744a;
        int iM38267d0 = (c9397l7.m38018w().m38036H(null, C9277e5.f35206U0) ? c9566va.m38267d0(th2) : 2) - 1;
        if (iM38267d0 == 0) {
            c9397l7.mo38001a().m37624r().m38563c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", C9227b6.m37616x(c9566va.f35744a.m37997L().m38121q()), C9227b6.m37616x(th2.toString()));
            c9566va.m38265b0(1);
            c9566va.m38295w0().add(this.f35364a);
            return;
        }
        if (iM38267d0 != 1) {
            c9397l7.mo38001a().m37621o().m38563c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", C9227b6.m37616x(c9566va.f35744a.m37997L().m38121q()), th2);
            m37829a();
            c9566va.m38265b0(1);
            c9566va.m38297x0();
            return;
        }
        c9566va.m38295w0().add(this.f35364a);
        if (c9566va.m38264a0() > ((Integer) C9277e5.f35276x0.m37699b(null)).intValue()) {
            c9566va.m38265b0(1);
            c9397l7.mo38001a().m37624r().m38563c("registerTriggerAsync failed. May try later. App ID, throwable", C9227b6.m37616x(c9566va.f35744a.m37997L().m38121q()), C9227b6.m37616x(th2.toString()));
        } else {
            c9397l7.mo38001a().m37624r().m38564d("registerTriggerAsync failed. App ID, delay in seconds, throwable", C9227b6.m37616x(c9566va.f35744a.m37997L().m38121q()), C9227b6.m37616x(String.valueOf(c9566va.m38264a0())), C9227b6.m37616x(th2.toString()));
            c9566va.m38259V(c9566va.m38264a0());
            int iM38264a0 = c9566va.m38264a0();
            c9566va.m38265b0(iM38264a0 + iM38264a0);
        }
    }

    @Override // pe.InterfaceC10010q
    public final void onSuccess(Object obj) {
        C9566va c9566va = this.f35365b;
        c9566va.mo37719h();
        m37829a();
        c9566va.m38263Z(false);
        c9566va.m38265b0(1);
        c9566va.f35744a.mo38001a().m37628v().m38562b("Successfully registered trigger URI", this.f35364a.f36054f);
        c9566va.m38297x0();
    }
}
