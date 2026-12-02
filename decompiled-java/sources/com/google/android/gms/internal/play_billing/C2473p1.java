package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2473p1 extends AbstractC2451n1 {
    public /* synthetic */ C2473p1(C2550w1 c2550w1) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: a */
    public final C2418k1 mo11982a(AbstractC2506s1 abstractC2506s1, C2418k1 c2418k1) {
        C2418k1 c2418k2;
        synchronized (abstractC2506s1) {
            try {
                c2418k2 = abstractC2506s1.f9395b;
                if (c2418k2 != c2418k1) {
                    abstractC2506s1.f9395b = c2418k1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2418k2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: b */
    public final C2495r1 mo11983b(AbstractC2506s1 abstractC2506s1, C2495r1 c2495r1) {
        C2495r1 c2495r2;
        synchronized (abstractC2506s1) {
            try {
                c2495r2 = abstractC2506s1.f9396c;
                if (c2495r2 != c2495r1) {
                    abstractC2506s1.f9396c = c2495r1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2495r2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: c */
    public final void mo11984c(C2495r1 c2495r1, C2495r1 c2495r2) {
        c2495r1.f9382b = c2495r2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: d */
    public final void mo11985d(C2495r1 c2495r1, Thread thread) {
        c2495r1.f9381a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: e */
    public final boolean mo11986e(AbstractC2506s1 abstractC2506s1, C2418k1 c2418k1, C2418k1 c2418k2) {
        synchronized (abstractC2506s1) {
            try {
                if (abstractC2506s1.f9395b != c2418k1) {
                    return false;
                }
                abstractC2506s1.f9395b = c2418k2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: f */
    public final boolean mo11987f(AbstractC2506s1 abstractC2506s1, Object obj, Object obj2) {
        synchronized (abstractC2506s1) {
            try {
                if (abstractC2506s1.f9394a != obj) {
                    return false;
                }
                abstractC2506s1.f9394a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: g */
    public final boolean mo11988g(AbstractC2506s1 abstractC2506s1, C2495r1 c2495r1, C2495r1 c2495r2) {
        synchronized (abstractC2506s1) {
            try {
                if (abstractC2506s1.f9396c != c2495r1) {
                    return false;
                }
                abstractC2506s1.f9396c = c2495r2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
