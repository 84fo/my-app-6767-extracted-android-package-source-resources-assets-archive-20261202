package p047ce;

import android.os.RemoteException;
import de.AbstractRunnableC3761r1;
import java.util.List;
import p457tb.C11292k;

/* JADX INFO: renamed from: ce.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C1573t extends AbstractRunnableC3761r1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f6492b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11292k f6493c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1534a0 f6494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1573t(C1534a0 c1534a0, C11292k c11292k, List list, C11292k c11292k2) {
        super(c11292k);
        this.f6494d = c1534a0;
        this.f6492b = list;
        this.f6493c = c11292k2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, de.k0] */
    @Override // de.AbstractRunnableC3761r1
    /* JADX INFO: renamed from: c */
    public final void mo8321c() {
        try {
            this.f6494d.f6423b.m19310e().mo19327V0(this.f6494d.f6422a, C1534a0.m8259i(this.f6492b), C1534a0.m8260j(), new BinderC1579w(this.f6494d, this.f6493c));
        } catch (RemoteException e10) {
            C1534a0.f6420c.m19368c(e10, "deferredUninstall(%s)", this.f6492b);
            this.f6493c.m44265d(new RuntimeException(e10));
        }
    }
}
