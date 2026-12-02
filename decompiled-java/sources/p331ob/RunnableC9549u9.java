package p331ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.u9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9549u9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f35993a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35994b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35995c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9566va f35996d;

    public RunnableC9549u9(C9566va c9566va, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f35993a = atomicReference;
        this.f35994b = str2;
        this.f35995c = str3;
        Objects.requireNonNull(c9566va);
        this.f35996d = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35996d.f35744a.m37995J().m38521e0(this.f35993a, null, this.f35994b, this.f35995c);
    }
}
