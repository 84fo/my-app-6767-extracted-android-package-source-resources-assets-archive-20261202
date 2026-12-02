package p331ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.y9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9613y9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f36179a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f36180b;

    public RunnableC9613y9(C9566va c9566va, AtomicReference atomicReference) {
        this.f36179a = atomicReference;
        Objects.requireNonNull(c9566va);
        this.f36180b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f36179a;
        synchronized (atomicReference) {
            try {
                try {
                    C9566va c9566va = this.f36180b;
                    atomicReference.set(c9566va.f35744a.m38018w().m38031C(c9566va.f35744a.m37997L().m38121q(), C9277e5.f35224c0));
                    this.f36179a.notify();
                } catch (Throwable th2) {
                    this.f36179a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
