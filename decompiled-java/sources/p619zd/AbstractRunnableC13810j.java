package p619zd;

import p457tb.C11292k;

/* JADX INFO: renamed from: zd.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC13810j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C11292k f50220a;

    public AbstractRunnableC13810j() {
        this.f50220a = null;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo50391a();

    /* JADX INFO: renamed from: b */
    public final C11292k m52331b() {
        return this.f50220a;
    }

    /* JADX INFO: renamed from: c */
    public final void m52332c(Exception exc) {
        C11292k c11292k = this.f50220a;
        if (c11292k != null) {
            c11292k.m44265d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo50391a();
        } catch (Exception e10) {
            m52332c(e10);
        }
    }

    public AbstractRunnableC13810j(C11292k c11292k) {
        this.f50220a = c11292k;
    }
}
