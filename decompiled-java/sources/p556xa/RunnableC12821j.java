package p556xa;

import p501v9.C12002h;

/* JADX INFO: renamed from: xa.j */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC12821j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12823l f47051a;

    public /* synthetic */ RunnableC12821j(C12823l c12823l, C12820i c12820i) {
        this.f47051a = c12823l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jM49106a = this.f47051a.m49106a();
        if (jM49106a == -1 || C12002h.m46540d().mo46534a() <= jM49106a) {
            return;
        }
        C12823l.m49103e(this.f47051a.f47053a);
    }
}
