package p331ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.ba */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9231ba implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f35043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35044b;

    public RunnableC9231ba(C9566va c9566va, AtomicReference atomicReference) {
        this.f35043a = atomicReference;
        Objects.requireNonNull(c9566va);
        this.f35044b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f35043a;
        synchronized (atomicReference) {
            try {
                try {
                    C9566va c9566va = this.f35044b;
                    atomicReference.set(Double.valueOf(c9566va.f35744a.m38018w().m38035G(c9566va.f35744a.m37997L().m38121q(), C9277e5.f35233f0)));
                    this.f35043a.notify();
                } catch (Throwable th2) {
                    this.f35043a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
