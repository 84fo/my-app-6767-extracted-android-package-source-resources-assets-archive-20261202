package p331ob;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.gc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9318gc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35372a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f35373b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9339i f35374c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9616yc f35375d;

    public RunnableC9318gc(C9616yc c9616yc, boolean z10, C9338hf c9338hf, boolean z11, C9339i c9339i, C9339i c9339i2) {
        this.f35372a = c9338hf;
        this.f35373b = z11;
        this.f35374c = c9339i;
        Objects.requireNonNull(c9616yc);
        this.f35375d = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f35375d;
        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
        if (interfaceC9345i5M38505N == null) {
            c9616yc.f35744a.mo38001a().m37621o().m38561a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        C9338hf c9338hf = this.f35372a;
        C9177s.m37507l(c9338hf);
        c9616yc.m38518b0(interfaceC9345i5M38505N, this.f35373b ? null : this.f35374c, c9338hf);
        c9616yc.m38501J();
    }
}
