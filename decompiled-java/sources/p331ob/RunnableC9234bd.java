package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.bd */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9234bd implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9570ve f35049a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Runnable f35050b;

    public RunnableC9234bd(C9319gd c9319gd, C9570ve c9570ve, Runnable runnable) {
        this.f35049a = c9570ve;
        this.f35050b = runnable;
        Objects.requireNonNull(c9319gd);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9570ve c9570ve = this.f35049a;
        c9570ve.m38317E();
        c9570ve.m38315D(this.f35050b);
        c9570ve.m38376r();
    }
}
