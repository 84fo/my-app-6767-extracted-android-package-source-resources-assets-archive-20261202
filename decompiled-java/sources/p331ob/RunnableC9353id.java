package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.id */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9353id implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f35536a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9488qd f35537b;

    public RunnableC9353id(C9488qd c9488qd, long j10) {
        this.f35536a = j10;
        Objects.requireNonNull(c9488qd);
        this.f35537b = c9488qd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35537b.m38156s(this.f35536a);
    }
}
