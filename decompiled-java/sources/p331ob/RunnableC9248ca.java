package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.ca */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9248ca implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Boolean f35097a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35098b;

    public RunnableC9248ca(C9566va c9566va, Boolean bool) {
        this.f35097a = bool;
        Objects.requireNonNull(c9566va);
        this.f35098b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35098b.m38260W(this.f35097a, true);
    }
}
