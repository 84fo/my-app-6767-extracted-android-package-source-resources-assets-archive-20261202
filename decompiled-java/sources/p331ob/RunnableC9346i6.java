package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.i6 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9346i6 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f35515a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9362j6 f35516b;

    public RunnableC9346i6(C9362j6 c9362j6, boolean z10) {
        this.f35515a = z10;
        Objects.requireNonNull(c9362j6);
        this.f35516b = c9362j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35516b.m37974c().m38379s0(this.f35515a);
    }
}
