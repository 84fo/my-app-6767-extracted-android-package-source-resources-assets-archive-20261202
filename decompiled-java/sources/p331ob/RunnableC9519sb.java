package p331ob;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.sb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9519sb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35928a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f35929b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9236bf f35930c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9616yc f35931d;

    public RunnableC9519sb(C9616yc c9616yc, C9338hf c9338hf, boolean z10, C9236bf c9236bf) {
        this.f35928a = c9338hf;
        this.f35929b = z10;
        this.f35930c = c9236bf;
        Objects.requireNonNull(c9616yc);
        this.f35931d = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f35931d;
        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
        if (interfaceC9345i5M38505N == null) {
            c9616yc.f35744a.mo38001a().m37621o().m38561a("Discarding data. Failed to set user property");
            return;
        }
        C9338hf c9338hf = this.f35928a;
        C9177s.m37507l(c9338hf);
        c9616yc.m38518b0(interfaceC9345i5M38505N, this.f35929b ? null : this.f35930c, c9338hf);
        c9616yc.m38501J();
    }
}
