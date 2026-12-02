package p216jb;

import p457tb.C11292k;

/* JADX INFO: renamed from: jb.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC6818e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C11292k f26244a;

    public AbstractRunnableC6818e() {
        this.f26244a = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo28770a(Exception exc) {
        C11292k c11292k = this.f26244a;
        if (c11292k != null) {
            c11292k.m44265d(exc);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo28771b();

    /* JADX INFO: renamed from: c */
    public final C11292k m28772c() {
        return this.f26244a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo28771b();
        } catch (Exception e10) {
            mo28770a(e10);
        }
    }

    public AbstractRunnableC6818e(C11292k c11292k) {
        this.f26244a = c11292k;
    }
}
