package p331ob;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import java.util.Objects;

/* JADX INFO: renamed from: ob.w9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9581w9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2251x1 f36121a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f36122b;

    public RunnableC9581w9(C9566va c9566va, InterfaceC2251x1 interfaceC2251x1) {
        this.f36121a = interfaceC2251x1;
        Objects.requireNonNull(c9566va);
        this.f36122b = c9566va;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        C9566va c9566va = this.f36122b;
        C9397l7 c9397l7 = c9566va.f35744a.m38021z().f35744a;
        if (c9397l7.m38019x().m38138w().m38232o(EnumC9548u8.ANALYTICS_STORAGE)) {
            if (!c9397l7.m38019x().m38129A(c9397l7.mo38005e().mo46534a()) && c9397l7.m38019x().f35805r.m38061a() != 0) {
                lValueOf = Long.valueOf(c9397l7.m38019x().f35805r.m38061a());
            }
            if (lValueOf == null) {
                c9566va.f35744a.m37988C().m37780b0(this.f36121a, lValueOf.longValue());
            } else {
                try {
                    this.f36121a.mo11129l(null);
                    return;
                } catch (RemoteException e10) {
                    this.f36122b.f35744a.mo38001a().m37621o().m38562b("getSessionId failed with exception", e10);
                    return;
                }
            }
        }
        c9397l7.mo38001a().m37626t().m38561a("Analytics storage consent denied; will not get session id");
        lValueOf = null;
        if (lValueOf == null) {
            this.f36121a.mo11129l(null);
            return;
        }
        c9566va.f35744a.m37988C().m37780b0(this.f36121a, lValueOf.longValue());
    }
}
