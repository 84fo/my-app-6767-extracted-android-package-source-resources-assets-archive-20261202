package p331ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.p9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9467p9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f35820a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35821b;

    public RunnableC9467p9(C9566va c9566va, AtomicReference atomicReference) {
        this.f35820a = atomicReference;
        Objects.requireNonNull(c9566va);
        this.f35821b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f35820a;
        synchronized (atomicReference) {
            try {
                try {
                    C9566va c9566va = this.f35821b;
                    atomicReference.set(Boolean.valueOf(c9566va.f35744a.m38018w().m38036H(c9566va.f35744a.m37997L().m38121q(), C9277e5.f35221b0)));
                    this.f35820a.notify();
                } catch (Throwable th2) {
                    this.f35820a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
