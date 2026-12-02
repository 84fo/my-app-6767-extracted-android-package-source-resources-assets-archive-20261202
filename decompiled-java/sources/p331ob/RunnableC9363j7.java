package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.j7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9363j7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9247c9 f35545a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9397l7 f35546b;

    public RunnableC9363j7(C9397l7 c9397l7, C9247c9 c9247c9) {
        this.f35545a = c9247c9;
        Objects.requireNonNull(c9397l7);
        this.f35546b = c9397l7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9397l7 c9397l7 = this.f35546b;
        C9247c9 c9247c9 = this.f35545a;
        c9397l7.m38016p(c9247c9);
        c9397l7.m38017v(c9247c9.f35093d);
    }
}
