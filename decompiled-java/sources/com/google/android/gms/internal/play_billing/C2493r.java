package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2493r {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2329c0 f9379a;

    static {
        AbstractC2329c0 c2482q;
        try {
            SystemClock.elapsedRealtimeNanos();
            c2482q = new C2471p();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c2482q = new C2482q();
        }
        f9379a = c2482q;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC2329c0 m12073a() {
        return f9379a;
    }
}
