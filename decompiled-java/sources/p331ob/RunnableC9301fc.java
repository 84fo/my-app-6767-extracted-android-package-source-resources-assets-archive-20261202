package p331ob;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.fc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9301fc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35333a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f35334b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9340i0 f35335c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9616yc f35336d;

    public RunnableC9301fc(C9616yc c9616yc, boolean z10, C9338hf c9338hf, boolean z11, C9340i0 c9340i0, String str) {
        this.f35333a = c9338hf;
        this.f35334b = z11;
        this.f35335c = c9340i0;
        Objects.requireNonNull(c9616yc);
        this.f35336d = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f35336d;
        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
        if (interfaceC9345i5M38505N == null) {
            c9616yc.f35744a.mo38001a().m37621o().m38561a("Discarding data. Failed to send event to service");
            return;
        }
        C9338hf c9338hf = this.f35333a;
        C9177s.m37507l(c9338hf);
        c9616yc.m38518b0(interfaceC9345i5M38505N, this.f35334b ? null : this.f35335c, c9338hf);
        c9616yc.m38501J();
    }
}
