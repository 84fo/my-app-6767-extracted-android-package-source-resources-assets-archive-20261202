package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.fa */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9299fa implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9564v8 f35329a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f35330b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f35331c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9566va f35332d;

    public RunnableC9299fa(C9566va c9566va, C9564v8 c9564v8, long j10, boolean z10) {
        this.f35329a = c9564v8;
        this.f35330b = j10;
        this.f35331c = z10;
        Objects.requireNonNull(c9566va);
        this.f35332d = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9566va c9566va = this.f35332d;
        C9564v8 c9564v8 = this.f35329a;
        c9566va.m38278o(c9564v8);
        c9566va.m38261X(c9564v8, this.f35330b, false, this.f35331c);
    }
}
