package ge;

import p457tb.C11292k;

/* JADX INFO: renamed from: ge.u0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC5916u0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C11292k f22996a;

    public AbstractRunnableC5916u0() {
        this.f22996a = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo26148a(Exception exc) {
        C11292k c11292k = this.f22996a;
        if (c11292k != null) {
            c11292k.m44265d(exc);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo26076b();

    /* JADX INFO: renamed from: c */
    public final C11292k m26149c() {
        return this.f22996a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo26076b();
        } catch (Exception e10) {
            mo26148a(e10);
        }
    }

    public AbstractRunnableC5916u0(C11292k c11292k) {
        this.f22996a = c11292k;
    }
}
