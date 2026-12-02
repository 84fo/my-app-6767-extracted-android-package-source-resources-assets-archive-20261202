package p331ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.aa */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9214aa implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f34994a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f34995b;

    public RunnableC9214aa(C9566va c9566va, AtomicReference atomicReference) {
        this.f34994a = atomicReference;
        Objects.requireNonNull(c9566va);
        this.f34995b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f34994a;
        synchronized (atomicReference) {
            try {
                try {
                    C9566va c9566va = this.f34995b;
                    atomicReference.set(Integer.valueOf(c9566va.f35744a.m38018w().m38033E(c9566va.f35744a.m37997L().m38121q(), C9277e5.f35230e0)));
                    this.f34994a.notify();
                } catch (Throwable th2) {
                    this.f34994a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
