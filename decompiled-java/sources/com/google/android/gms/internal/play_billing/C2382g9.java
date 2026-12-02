package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2382g9 extends AbstractC2561x1 {
    public C2382g9() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: a */
    public final void mo11787a(C2492q9 c2492q9, C2492q9 c2492q10) {
        c2492q9.f9378b = c2492q10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: b */
    public final void mo11788b(C2492q9 c2492q9, Thread thread) {
        c2492q9.f9377a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: c */
    public final boolean mo11789c(C2514s9 c2514s9, C2422k5 c2422k5, C2422k5 c2422k6) {
        synchronized (c2514s9) {
            try {
                if (c2514s9.f9552b != c2422k5) {
                    return false;
                }
                c2514s9.f9552b = c2422k6;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: d */
    public final boolean mo11790d(C2514s9 c2514s9, Object obj, Object obj2) {
        synchronized (c2514s9) {
            try {
                if (c2514s9.f9551a != obj) {
                    return false;
                }
                c2514s9.f9551a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: e */
    public final boolean mo11791e(C2514s9 c2514s9, C2492q9 c2492q9, C2492q9 c2492q10) {
        synchronized (c2514s9) {
            try {
                if (c2514s9.f9553c != c2492q9) {
                    return false;
                }
                c2514s9.f9553c = c2492q10;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
