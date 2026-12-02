package p619zd;

/* JADX INFO: renamed from: zd.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C13814n extends AbstractRunnableC13810j {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13820t f50227b;

    public C13814n(C13820t c13820t) {
        this.f50227b = c13820t;
    }

    @Override // p619zd.AbstractRunnableC13810j
    /* JADX INFO: renamed from: a */
    public final void mo50391a() {
        synchronized (this.f50227b.f50238f) {
            try {
                if (this.f50227b.f50243k.get() > 0 && this.f50227b.f50243k.decrementAndGet() > 0) {
                    this.f50227b.f50234b.m52329c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                C13820t c13820t = this.f50227b;
                if (c13820t.f50245m != null) {
                    c13820t.f50234b.m52329c("Unbind from service.", new Object[0]);
                    C13820t c13820t2 = this.f50227b;
                    c13820t2.f50233a.unbindService(c13820t2.f50244l);
                    this.f50227b.f50239g = false;
                    this.f50227b.f50245m = null;
                    this.f50227b.f50244l = null;
                }
                this.f50227b.m52355w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
