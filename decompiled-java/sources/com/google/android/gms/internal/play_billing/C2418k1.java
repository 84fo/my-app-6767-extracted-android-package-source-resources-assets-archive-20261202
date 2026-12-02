package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2418k1 {

    /* JADX INFO: renamed from: d */
    public static final C2418k1 f9227d = new C2418k1();

    /* JADX INFO: renamed from: a */
    public final Runnable f9228a;

    /* JADX INFO: renamed from: b */
    public final Executor f9229b;

    /* JADX INFO: renamed from: c */
    public C2418k1 f9230c;

    public C2418k1() {
        this.f9228a = null;
        this.f9229b = null;
    }

    public C2418k1(Runnable runnable, Executor executor) {
        this.f9228a = runnable;
        this.f9229b = executor;
    }
}
