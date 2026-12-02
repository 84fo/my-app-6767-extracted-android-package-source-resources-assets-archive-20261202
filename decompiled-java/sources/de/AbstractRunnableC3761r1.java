package de;

import p457tb.C11292k;

/* JADX INFO: renamed from: de.r1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC3761r1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C11292k f15876a;

    public AbstractRunnableC3761r1() {
        this.f15876a = null;
    }

    /* JADX INFO: renamed from: a */
    public final C11292k m19373a() {
        return this.f15876a;
    }

    /* JADX INFO: renamed from: b */
    public final void m19374b(Exception exc) {
        C11292k c11292k = this.f15876a;
        if (c11292k != null) {
            c11292k.m44265d(exc);
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo8321c();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo8321c();
        } catch (Exception e10) {
            m19374b(e10);
        }
    }

    public AbstractRunnableC3761r1(C11292k c11292k) {
        this.f15876a = c11292k;
    }
}
