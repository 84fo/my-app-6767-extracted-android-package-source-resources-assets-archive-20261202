package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9239c1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f35066a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9257d2 f35067b;

    public RunnableC9239c1(C9257d2 c9257d2, long j10) {
        this.f35066a = j10;
        Objects.requireNonNull(c9257d2);
        this.f35067b = c9257d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35067b.m37694n(this.f35066a);
    }
}
