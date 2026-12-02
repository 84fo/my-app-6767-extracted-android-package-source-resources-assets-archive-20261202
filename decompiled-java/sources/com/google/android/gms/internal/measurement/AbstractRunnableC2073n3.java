package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC2073n3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f8743a;

    /* JADX INFO: renamed from: b */
    public final long f8744b;

    /* JADX INFO: renamed from: c */
    public final boolean f8745c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2289z3 f8746d;

    public AbstractRunnableC2073n3(C2289z3 c2289z3, boolean z10) {
        Objects.requireNonNull(c2289z3);
        this.f8746d = c2289z3;
        this.f8743a = c2289z3.f9044b.mo46534a();
        this.f8744b = c2289z3.f9044b.mo46535b();
        this.f8745c = z10;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo9952a();

    /* JADX INFO: renamed from: b */
    public void mo9953b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f8746d.m11482l()) {
            mo9953b();
            return;
        }
        try {
            mo9952a();
        } catch (Exception e10) {
            this.f8746d.m11480j(e10, false, this.f8745c);
            mo9953b();
        }
    }
}
