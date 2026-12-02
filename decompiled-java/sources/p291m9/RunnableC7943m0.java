package p291m9;

import android.util.Log;
import p242k9.C7038b;

/* JADX INFO: renamed from: m9.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7943m0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7038b f29965a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7946n0 f29966b;

    public RunnableC7943m0(C7946n0 c7946n0, C7038b c7038b) {
        this.f29966b = c7946n0;
        this.f29965a = c7038b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7946n0 c7946n0 = this.f29966b;
        C7934j0 c7934j0 = (C7934j0) c7946n0.f29975f.f29920o.get(c7946n0.f29971b);
        if (c7934j0 == null) {
            return;
        }
        if (!this.f29965a.m29530F3()) {
            c7934j0.m32513F(this.f29965a, null);
            return;
        }
        this.f29966b.f29974e = true;
        if (this.f29966b.f29970a.requiresSignIn()) {
            this.f29966b.m32558i();
            return;
        }
        try {
            C7946n0 c7946n1 = this.f29966b;
            c7946n1.f29970a.getRemoteService(null, c7946n1.f29970a.mo26741c());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            this.f29966b.f29970a.disconnect("Failed to get service from broker.");
            c7934j0.m32513F(new C7038b(10), null);
        }
    }
}
