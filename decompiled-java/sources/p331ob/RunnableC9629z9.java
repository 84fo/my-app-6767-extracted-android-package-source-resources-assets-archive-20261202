package p331ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.z9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9629z9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f36223a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f36224b;

    public RunnableC9629z9(C9566va c9566va, AtomicReference atomicReference) {
        this.f36223a = atomicReference;
        Objects.requireNonNull(c9566va);
        this.f36224b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f36223a;
        synchronized (atomicReference) {
            try {
                try {
                    C9566va c9566va = this.f36224b;
                    atomicReference.set(Long.valueOf(c9566va.f35744a.m38018w().m38032D(c9566va.f35744a.m37997L().m38121q(), C9277e5.f35227d0)));
                    this.f36223a.notify();
                } catch (Throwable th2) {
                    this.f36223a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
