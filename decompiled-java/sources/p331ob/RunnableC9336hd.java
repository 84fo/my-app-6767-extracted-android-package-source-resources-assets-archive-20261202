package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.hd */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9336hd implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f35459a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9488qd f35460b;

    public RunnableC9336hd(C9488qd c9488qd, long j10) {
        this.f35459a = j10;
        Objects.requireNonNull(c9488qd);
        this.f35460b = c9488qd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35460b.m38155r(this.f35459a);
    }
}
