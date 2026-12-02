package p047ce;

import android.os.RemoteException;
import de.AbstractRunnableC3761r1;
import de.C3737j1;
import java.util.ArrayList;
import java.util.Collection;
import p457tb.C11292k;

/* JADX INFO: renamed from: ce.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C1571s extends AbstractRunnableC3761r1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Collection f6487b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Collection f6488c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3737j1 f6489d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C11292k f6490e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1534a0 f6491f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1571s(C1534a0 c1534a0, C11292k c11292k, Collection collection, Collection collection2, C3737j1 c3737j1, C11292k c11292k2) {
        super(c11292k);
        this.f6491f = c1534a0;
        this.f6487b = collection;
        this.f6488c = collection2;
        this.f6489d = c3737j1;
        this.f6490e = c11292k2;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [android.os.IInterface, de.k0] */
    @Override // de.AbstractRunnableC3761r1
    /* JADX INFO: renamed from: c */
    public final void mo8321c() {
        ArrayList arrayListM8259i = C1534a0.m8259i(this.f6487b);
        arrayListM8259i.addAll(C1534a0.m8258h(this.f6488c));
        try {
            this.f6489d.m19336b(2);
            this.f6491f.f6423b.m19310e().mo19328l0(this.f6491f.f6422a, arrayListM8259i, C1534a0.m8255b(this.f6489d), new BinderC1583y(this.f6491f, this.f6490e));
        } catch (RemoteException e10) {
            C1534a0.f6420c.m19368c(e10, "startInstall(%s,%s)", this.f6487b, this.f6488c);
            this.f6490e.m44265d(new RuntimeException(e10));
        }
    }
}
