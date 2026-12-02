package de;

/* JADX INFO: renamed from: de.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3773v1 extends AbstractRunnableC3761r1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3726g f15886b;

    public C3773v1(C3726g c3726g) {
        this.f15886b = c3726g;
    }

    @Override // de.AbstractRunnableC3761r1
    /* JADX INFO: renamed from: c */
    public final void mo8321c() {
        synchronized (this.f15886b.f15835f) {
            try {
                if (this.f15886b.f15840k.get() > 0 && this.f15886b.f15840k.decrementAndGet() > 0) {
                    this.f15886b.f15831b.m19369d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                C3726g c3726g = this.f15886b;
                if (c3726g.f15842m != null) {
                    c3726g.f15831b.m19369d("Unbind from service.", new Object[0]);
                    C3726g c3726g2 = this.f15886b;
                    c3726g2.f15830a.unbindService(c3726g2.f15841l);
                    this.f15886b.f15836g = false;
                    this.f15886b.f15842m = null;
                    this.f15886b.f15841l = null;
                }
                this.f15886b.m19315w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
